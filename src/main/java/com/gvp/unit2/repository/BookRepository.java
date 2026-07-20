package com.gvp.unit2.repository;

import com.gvp.unit2.model.Book;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

/** In-memory store standing in for a real repository/DAO - see {@link CategoryRepository}. */
@Repository
public class BookRepository {

	private final Map<Long, Book> store = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(0);

	public Book save(Book book) {
		if (book.getId() == null) {
			book.setId(idSequence.incrementAndGet());
		}
		store.put(book.getId(), book);
		return book;
	}

	public List<Book> findAll() {
		return List.copyOf(store.values());
	}

	public Optional<Book> findById(Long id) {
		return Optional.ofNullable(store.get(id));
	}

	public long countByCategoryId(Long categoryId) {
		return store.values().stream().filter(b -> b.getCategoryId().equals(categoryId)).count();
	}

	public void deleteById(Long id) {
		store.remove(id);
	}
}
