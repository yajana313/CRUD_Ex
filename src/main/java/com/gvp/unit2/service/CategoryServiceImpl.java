package com.gvp.unit2.service;

import com.gvp.unit2.exception.ResourceNotFoundException;
import com.gvp.unit2.model.Category;
import com.gvp.unit2.model.dto.CategoryRequest;
import com.gvp.unit2.model.dto.CategoryResponse;
import com.gvp.unit2.repository.BookRepository;
import com.gvp.unit2.repository.CategoryRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** 2.1 Constructor injection of both repositories - see {@link com.gvp.unit2.beans.GreetingClientConstructor} for why. */
@Service
public class CategoryServiceImpl implements CategoryService {

	private static final Logger log = LoggerFactory.getLogger(CategoryServiceImpl.class);

	private final CategoryRepository categoryRepository;
	private final BookRepository bookRepository;

	public CategoryServiceImpl(CategoryRepository categoryRepository, BookRepository bookRepository) {
		this.categoryRepository = categoryRepository;
		this.bookRepository = bookRepository;
	}

	@Override
	public List<CategoryResponse> findAll() {
		log.debug("Fetching all categories");
		return categoryRepository.findAll().stream().map(this::toResponse).toList();
	}

	@Override
	public CategoryResponse findById(Long id) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
		return toResponse(category);
	}

	@Override
	public CategoryResponse create(CategoryRequest request) {
		Category category = new Category(null, request.getName(), request.getDescription());
		Category saved = categoryRepository.save(category);
		log.info("Created category '{}' with id {}", saved.getName(), saved.getId());
		return toResponse(saved);
	}

	private CategoryResponse toResponse(Category category) {
		long bookCount = bookRepository.countByCategoryId(category.getId());
		return new CategoryResponse(category.getId(), category.getName(), category.getDescription(), bookCount);
	}
}
