package com.gvp.unit2.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Plain domain model - held in memory only, see {@link com.gvp.unit2.repository.BookRepository}. */
public class Book {

	private Long id;
	private String title;
	private String author;
	private String isbn;
	private Long categoryId;
	private BigDecimal price;
	private int stock;
	private LocalDate publishedDate;

	public Book() {
	}

	public Book(Long id, String title, String author, String isbn, Long categoryId,
			BigDecimal price, int stock, LocalDate publishedDate) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.categoryId = categoryId;
		this.price = price;
		this.stock = stock;
		this.publishedDate = publishedDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}
}
