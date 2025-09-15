package co.com.cristianavila.franquicia.r2dbc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table("products")
public class ProductDto {

    @Id
    private UUID id;
    private String name;
    private int stock;
    private UUID branchId;
}
