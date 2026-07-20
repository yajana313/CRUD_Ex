package com.gvp.unit2.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PastOrPresent;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 2.3 Validation - the incoming payload for create/update. Bean Validation annotations are
 * checked automatically wherever this DTO is annotated with @Valid in a controller method.
 */
public class BookRequest {

	@NotBlank(message = "title is required")
	private String title;

	@NotBlank(message = "author is required")
	private String author;

	@NotBlank(message = "isbn is required")
	@Pattern(regexp = "^(97(8|9))?\\d{9}(\\d|X)$", message = "isbn must be a valid ISBN-10 or ISBN-13")
	private String isbn;

	@NotNull(message = "categoryId is required")
	private Long categoryId;

	@NotNull(message = "price is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "price must be greater than 0")
	private BigDecimal price;

	@NotNull(message = "stock is required")
	@Min(value = 0, message = "stock cannot be negative")
	private Integer stock;

	@NotNull(message = "publishedDate is required")
	@PastOrPresent(message = "publishedDate cannot be in the future")
	private LocalDate publishedDate;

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

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}
}
