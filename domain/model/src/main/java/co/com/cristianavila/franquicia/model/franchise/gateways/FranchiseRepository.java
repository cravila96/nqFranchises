package co.com.cristianavila.franquicia.model.franchise.gateways;

import co.com.cristianavila.franquicia.model.branch.BranchStockReport;
import co.com.cristianavila.franquicia.model.franchise.Franchise;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface FranchiseRepository {

    Mono<Franchise> createFranchise(Franchise franchise);
    Mono<Franchise> getFranchise(UUID franchiseId);
    Flux<BranchStockReport> findMostStockedProductByFranchise(UUID franchiseId);
}
