package co.com.cristianavila.franquicia.model.branch;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BranchStockReport {
    private String branchName;
    private UUID branchId;
    private MostStockedProductInfo mostStockedProduct;
}