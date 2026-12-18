package com.assettracking.controller;

import com.assettracking.dto.CategoryDTO.CategoryRequestDTO;
import com.assettracking.dto.CategoryDTO.CategoryResponseDTO;
import com.assettracking.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategory(){
        return ResponseEntity.ok().body(categoryService.getAllCategory());
    }

    @GetMapping("/categories/{category}")
    public ResponseEntity<CategoryResponseDTO> getCategoryByName(@PathVariable String name){
        return ResponseEntity.ok().body(categoryService.getCategoryByName(name));
    }

    @PostMapping("/categories")
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CategoryRequestDTO categoryRequestDTO){
        return ResponseEntity.ok().body(categoryService.createCategory(categoryRequestDTO));
    }

    @GetMapping("/categories/search")
    public ResponseEntity<List<CategoryResponseDTO>> searchCategory(@RequestParam String category){
        return ResponseEntity.ok().body(categoryService.searchCategory(category));
    }

    @PatchMapping("/categories/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long id,@RequestBody CategoryRequestDTO categoryRequestDTO){
        return ResponseEntity.ok().body(categoryService.updateCategory(id,categoryRequestDTO));
    }


}
