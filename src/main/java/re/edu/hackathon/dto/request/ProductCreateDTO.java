package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProductCreateDTO {

    @NotBlank(message = "Tên không được bỏ trống")
    private String name;
    @NotBlank(message = "Mã vạch không được bỏ trống")
    private String sku;
    @NotNull(message = "Số lượng không được bỏ trống")
    @Min(value = 0, message = "Số lượng phải lớn hơn hoặc bằng 0")
    private int quantity;
    @NotNull(message = "Giá tiền k được bỏ trống")
    @Min(value = 0, message = "giá tiền khôngdudowcjjc  nhỏ hơn 0")
    private double price;
    @NotBlank(message = " mô tả k được để trống")
    private String description;
    @NotBlank(message = "Danh mmucj không được bỏ trống")
    private String category;
    @NotBlank(message ="thương hiệu k được bỏ trống")
    private String brand;

}
