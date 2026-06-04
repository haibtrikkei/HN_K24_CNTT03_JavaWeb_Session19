package ra.demo.model.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CategoryDTO {
    @NotEmpty(message = "Mã danh mục không được để trống")
    private String cateId;
    @NotEmpty(message = "Tên danh mục không được để trống")
    private String cateName;
    @NotNull(message = "Trạng thái danh mục không được để trống")
    private Boolean status;
}
