package co.com.cristianavila.franquicia.usecase.franchise;

import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.model.franchise.gateways.FranchiseRepository;
import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import co.com.cristianavila.franquicia.model.branch.BranchStockReport;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
public class FranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> createFranchise(Franchise franchise){
        return franchiseRepository.createFranchise(franchise);
    }

    private Mono<Franchise> getFranchise(UUID franchiseId){
        return franchiseRepository.getFranchise(franchiseId);
    }

    public Flux<BranchStockReport> getMostStockedProductsByFranchise(UUID franchiseId) {
        return getFranchise(franchiseId)
                .switchIfEmpty(Mono.error(() -> new GenericError(ErrorType.E0003)))
                .flatMapMany(franchise -> franchiseRepository.findMostStockedProductByFranchise(franchise.getId()));
    }

}
