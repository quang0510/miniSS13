package re.edu.hackathon.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductPathDTO {
    private String name;
    private String sku;

    private int quantity;
    private double price;
    private String description;

    private String category;
    private String brand;


}
