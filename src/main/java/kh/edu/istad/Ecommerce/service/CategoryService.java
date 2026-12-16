
package kh.edu.istad.Ecommerce.service;

import kh.edu.istad.Ecommerce.dto.CategoryCreateRequest;
import kh.edu.istad.Ecommerce.dto.CategoryResponse;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    void deleteById(UUID id);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    List<CategoryResponse> getAll();

    CategoryResponse getById(UUID id);
}
