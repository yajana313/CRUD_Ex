package com.gvp.unit2.controller;

import com.gvp.unit2.model.dto.ApiResponse;
import com.gvp.unit2.model.dto.BookRequest;
import com.gvp.unit2.model.dto.BookResponse;
import com.gvp.unit2.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 2.3 Spring MVC - @RestController = @Controller + @ResponseBody: every method's return
 * value is serialized straight to the HTTP response body (JSON, via Jackson) instead of
 * being resolved to a view name.
 */
@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books", description = "CRUD for the book catalog (in-memory mock data)")
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@Operation(summary = "List books, optionally filtered by category and stock status")
	@GetMapping
	public ApiResponse<List<BookResponse>> getAllBooks(
			@Parameter(description = "Filter by category id") @RequestParam(required = false) Long categoryId,
			@Parameter(description = "Filter by stock availability") @RequestParam(required = false) Boolean inStock) {
		List<BookResponse> books = bookService.findAll(categoryId, inStock);
		return ApiResponse.ok("Books fetched successfully", books);
	}

	@Operation(summary = "Get a single book by its id")
	@GetMapping("/{id}")
	public ApiResponse<BookResponse> getBookById(@PathVariable Long id) {
		return ApiResponse.ok("Book fetched successfully", bookService.findById(id));
	}

	@Operation(summary = "Create a new book")
	@PostMapping
	public ResponseEntity<ApiResponse<BookResponse>> createBook(@Valid @RequestBody BookRequest request) {
		BookResponse created = bookService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Book created successfully", created));
	}

	@Operation(summary = "Update an existing book")
	@PutMapping("/{id}")
	public ApiResponse<BookResponse> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
		return ApiResponse.ok("Book updated successfully", bookService.update(id, request));
	}

	@Operation(summary = "Delete a book")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
		bookService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
