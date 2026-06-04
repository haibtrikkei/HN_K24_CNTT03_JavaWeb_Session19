package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.CategoryDTO;
import ra.demo.model.dto.response.ApiDataResonse;
import ra.demo.model.entity.Category;
import ra.demo.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiDataResonse<List<Category>>> getCategories() {
        return new ResponseEntity<>(new ApiDataResonse<>(
                true,
                "Lấy danh sách danh mục thành công",
                categoryService.getCategories(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResonse<Category>> insertCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
        return new ResponseEntity<>(new ApiDataResonse<>(
                true,
                "Thêm mới danh mục thành công",
                categoryService.insertCategory(categoryDTO),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{cateId}")
    public ResponseEntity<ApiDataResonse<Category>> updateCategory(@PathVariable("cateId") String cateId, @RequestBody Category category) {
        return new ResponseEntity<>(new ApiDataResonse<>(
                true,
                "Cập nhật danh mục thành công",
                categoryService.updateCategory(cateId, category),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{cateId}")
    public ResponseEntity<ApiDataResonse<Boolean>> deleteCategory(@PathVariable("cateId")String cateId) throws Exception {
        return new ResponseEntity<>(new ApiDataResonse<>(
           true,
           "Xóa danh mục "+cateId+" thành công",
           categoryService.deleteCategory(cateId),
           null,
           HttpStatus.NO_CONTENT
        ), HttpStatus.NO_CONTENT);
    }
}
