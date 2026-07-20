package com.gvp.unit2.service;

import com.gvp.unit2.model.dto.CategoryRequest;
import com.gvp.unit2.model.dto.CategoryResponse;
import java.util.List;

public interface CategoryService {

	List<CategoryResponse> findAll();

	CategoryResponse findById(Long id);

	CategoryResponse create(CategoryRequest request);
}
