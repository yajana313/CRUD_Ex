package com.gvp.unit2.service;

import com.gvp.unit2.model.dto.BookRequest;
import com.gvp.unit2.model.dto.BookResponse;
import java.util.List;

public interface BookService {

	List<BookResponse> findAll(Long categoryId, Boolean inStock);

	BookResponse findById(Long id);

	BookResponse create(BookRequest request);

	BookResponse update(Long id, BookRequest request);

	void delete(Long id);
}
