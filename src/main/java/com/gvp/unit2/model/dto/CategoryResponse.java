package com.gvp.unit2.model.dto;

public class CategoryResponse {

	private Long id;
	private String name;
	private String description;
	private long bookCount;

	public CategoryResponse(Long id, String name, String description, long bookCount) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.bookCount = bookCount;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public long getBookCount() {
		return bookCount;
	}
}
