package co.com.cristianavila.franquicia.model.product;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class Product {
    private UUID id;
    private String name;
    private Integer stock;
    private UUID branchId;

}
