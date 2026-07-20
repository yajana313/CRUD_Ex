package com.gvp.unit2.service;

import com.gvp.unit2.exception.ResourceNotFoundException;
import com.gvp.unit2.model.Book;
import com.gvp.unit2.model.Category;
import com.gvp.unit2.model.dto.BookRequest;
import com.gvp.unit2.model.dto.BookResponse;
import com.gvp.unit2.repository.BookRepository;
import com.gvp.unit2.repository.CategoryRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

	private static final Logger log = LoggerFactory.getLogger(BookServiceImpl.class);

	private final BookRepository bookRepository;
	private final CategoryRepository categoryRepository;

	public BookServiceImpl(BookRepository bookRepository, CategoryRepository categoryRepository) {
		this.bookRepository = bookRepository;
		this.categoryRepository = categoryRepository;
	}

	@Override
	public List<BookResponse> findAll(Long categoryId, Boolean inStock) {
		log.debug("Fetching books, filters categoryId={}, inStock={}", categoryId, inStock);
		return bookRepository.findAll().stream()
				.filter(b -> categoryId == null || categoryId.equals(b.getCategoryId()))
				.filter(b -> inStock == null || inStock == (b.getStock() > 0))
				.map(this::toResponse)
				.toList();
	}

	@Override
	public BookResponse findById(Long id) {
		return toResponse(getBookOrThrow(id));
	}

	@Override
	public BookResponse create(BookRequest request) {
		requireCategoryExists(request.getCategoryId());
		Book book = new Book(null, request.getTitle(), request.getAuthor(), request.getIsbn(),
				request.getCategoryId(), request.getPrice(), request.getStock(), request.getPublishedDate());
		Book saved = bookRepository.save(book);
		log.info("Created book '{}' with id {}", saved.getTitle(), saved.getId());
		return toResponse(saved);
	}

	@Override
	public BookResponse update(Long id, BookRequest request) {
		Book existing = getBookOrThrow(id);
		requireCategoryExists(request.getCategoryId());
		existing.setTitle(request.getTitle());
		existing.setAuthor(request.getAuthor());
		existing.setIsbn(request.getIsbn());
		existing.setCategoryId(request.getCategoryId());
		existing.setPrice(request.getPrice());
		existing.setStock(request.getStock());
		existing.setPublishedDate(request.getPublishedDate());
		Book saved = bookRepository.save(existing);
		log.info("Updated book with id {}", saved.getId());
		return toResponse(saved);
	}

	@Override
	public void delete(Long id) {
		getBookOrThrow(id);
		bookRepository.deleteById(id);
		log.info("Deleted book with id {}", id);
	}

	private Book getBookOrThrow(Long id) {
		return bookRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
	}

	private void requireCategoryExists(Long categoryId) {
		if (!categoryRepository.existsById(categoryId)) {
			throw new ResourceNotFoundException("Category not found with id: " + categoryId);
		}
	}

	private BookResponse toResponse(Book book) {
		String categoryName = categoryRepository.findById(book.getCategoryId())
				.map(Category::getName)
				.orElse("Unknown");
		return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(),
				categoryName, book.getPrice(), book.getStock(), book.getPublishedDate());
	}
}
