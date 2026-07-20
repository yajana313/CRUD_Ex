package com.gvp.unit2.repository;

import com.gvp.unit2.model.Category;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

/**
 * No database in this project - an in-memory store standing in for a real repository/DAO.
 * Populated at startup by {@link com.gvp.unit2.runner.DataSeeder} (a CommandLineRunner),
 * not by a static initializer, so the seeding step itself is visible in the app's lifecycle.
 */
@Repository
public class CategoryRepository {

	private final Map<Long, Category> store = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(0);

	public Category save(Category category) {
		if (category.getId() == null) {
			category.setId(idSequence.incrementAndGet());
		}
		store.put(category.getId(), category);
		return category;
	}

	public List<Category> findAll() {
		return List.copyOf(store.values());
	}

	public Optional<Category> findById(Long id) {
		return Optional.ofNullable(store.get(id));
	}

	public boolean existsById(Long id) {
		return store.containsKey(id);
	}

	public void deleteById(Long id) {
		store.remove(id);
	}
}
