package com.gvp.unit2.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** What controllers actually return to clients - decoupled from the internal {@link com.gvp.unit2.model.Book}. */
public class BookResponse {

	private Long id;
	private String title;
	private String author;
	private String isbn;
	private String categoryName;
	private BigDecimal price;
	private int stock;
	private boolean inStock;
	private LocalDate publishedDate;

	public BookResponse(Long id, String title, String author, String isbn, String categoryName,
			BigDecimal price, int stock, LocalDate publishedDate) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.categoryName = categoryName;
		this.price = price;
		this.stock = stock;
		this.inStock = stock > 0;
		this.publishedDate = publishedDate;
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public int getStock() {
		return stock;
	}

	public boolean isInStock() {
		return inStock;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}
}
