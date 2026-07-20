package com.gvp.unit2.runner;

import com.gvp.unit2.model.Book;
import com.gvp.unit2.model.Category;
import com.gvp.unit2.repository.BookRepository;
import com.gvp.unit2.repository.CategoryRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 2.2 CommandLineRunner - run() executes exactly once, right after the application context
 * is fully started and before it starts serving requests. Used here to seed mock data since
 * there is no database. @Order controls execution order relative to other CommandLineRunners
 * (lower value runs first) - see {@link StartupInfoLogger}.
 */
@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

	private final CategoryRepository categoryRepository;
	private final BookRepository bookRepository;

	public DataSeeder(CategoryRepository categoryRepository, BookRepository bookRepository) {
		this.categoryRepository = categoryRepository;
		this.bookRepository = bookRepository;
	}

	@Override
	public void run(String... args) {
		log.info("[CommandLineRunner] Seeding mock data (no database configured)...");

		Category fiction = categoryRepository.save(new Category(null, "Fiction", "Novels and short stories"));
		Category nonFiction = categoryRepository.save(new Category(null, "Non-Fiction", "Biographies, essays, and facts"));
		Category tech = categoryRepository.save(new Category(null, "Technology", "Programming and computer science"));

		bookRepository.save(new Book(null, "The Silent Patient", "Alex Michaelides", "9781250301697",
				fiction.getId(), new BigDecimal("14.99"), 25, LocalDate.of(2019, 2, 5)));
		bookRepository.save(new Book(null, "Atomic Habits", "James Clear", "9780735211292",
				nonFiction.getId(), new BigDecimal("18.50"), 40, LocalDate.of(2018, 10, 16)));
		bookRepository.save(new Book(null, "Clean Code", "Robert C. Martin", "9780132350884",
				tech.getId(), new BigDecimal("32.00"), 0, LocalDate.of(2008, 8, 1)));
		bookRepository.save(new Book(null, "Spring Boot in Action", "Craig Walls", "9781617292545",
				tech.getId(), new BigDecimal("29.99"), 15, LocalDate.of(2015, 12, 28)));
		bookRepository.save(new Book(null, "Sapiens", "Yuval Noah Harari", "9780062316097",
				nonFiction.getId(), new BigDecimal("22.00"), 30, LocalDate.of(2015, 2, 10)));

		log.info("[CommandLineRunner] Seeded {} categories and {} books",
				categoryRepository.findAll().size(), bookRepository.findAll().size());
	}
}
