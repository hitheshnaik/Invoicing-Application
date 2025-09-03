package in.hithesh.billingsoftware.service;

import in.hithesh.billingsoftware.io.CategoryRequest;
import in.hithesh.billingsoftware.io.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {

    CategoryResponse add(CategoryRequest categoryRequest , MultipartFile file);

    List<CategoryResponse> read();

    void delete(String categoryId);

}
