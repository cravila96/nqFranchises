package co.com.cristianavila.franquicia.r2dbc.model;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BranchStockReportDto {
    private String branchName;
    private UUID branchId;
    private UUID productId;
    private String productName;
    private Integer stock;
}