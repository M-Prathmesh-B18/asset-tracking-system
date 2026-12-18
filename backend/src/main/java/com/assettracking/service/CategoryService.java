package com.assettracking.service;

import com.assettracking.dto.CategoryDTO.CategoryRequestDTO;
import com.assettracking.dto.CategoryDTO.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    public List<CategoryResponseDTO> getAllCategory();
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);
    public CategoryResponseDTO getCategoryByName(String name);
    public List<CategoryResponseDTO> searchCategory(String category);
    public CategoryResponseDTO updateCategory(Long id,CategoryRequestDTO categoryRequestDTO);
}
