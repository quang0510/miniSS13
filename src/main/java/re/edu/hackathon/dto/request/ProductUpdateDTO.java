package re.edu.hackathon.dto.request;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProductUpdateDTO {
    private String name;
    private String sku;

    private int quantity;
    private double price;
    private String description;

    private String category;
    private String brand;
}
