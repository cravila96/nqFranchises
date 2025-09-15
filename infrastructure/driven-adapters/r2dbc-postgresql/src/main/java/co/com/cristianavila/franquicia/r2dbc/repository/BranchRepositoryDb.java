package co.com.cristianavila.franquicia.r2dbc.repository;

import java.util.UUID;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import co.com.cristianavila.franquicia.r2dbc.model.BranchDto;
import co.com.cristianavila.franquicia.r2dbc.model.BranchStockReportDto;
import reactor.core.publisher.Flux;

public interface BranchRepositoryDb extends ReactiveCrudRepository<BranchDto, UUID> {

    @Query("""
            WITH RankedProducts AS (
                SELECT
                    b.name AS branch_name,
                    b.id AS branch_id,
                    p.id AS product_id,
                    p.name AS product_name,
                    p.stock,
                    ROW_NUMBER() OVER(PARTITION BY b.id ORDER BY p.stock DESC) as rn
                FROM
                    branches b
                JOIN
                    products p ON b.id = p.branch_id
                WHERE
                    b.franchise_id = :franchiseId
            )
            SELECT
                branch_name,
                branch_id,
                product_id,
                product_name,
                stock
            FROM RankedProducts WHERE rn = 1""")
    Flux<BranchStockReportDto> findMostStockedProductsByFranchise(UUID franchiseId);
}
