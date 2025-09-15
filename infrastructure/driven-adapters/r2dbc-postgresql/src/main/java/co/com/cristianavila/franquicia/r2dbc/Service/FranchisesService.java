package co.com.cristianavila.franquicia.r2dbc.Service;

import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.model.franchise.gateways.FranchiseRepository;
import co.com.cristianavila.franquicia.model.branch.BranchStockReport;
import co.com.cristianavila.franquicia.model.branch.MostStockedProductInfo;
import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import co.com.cristianavila.franquicia.r2dbc.model.FranchiseDto;
import co.com.cristianavila.franquicia.r2dbc.repository.BranchRepositoryDb;
import co.com.cristianavila.franquicia.r2dbc.repository.FranchiseRepositoryDb;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class FranchisesService implements FranchiseRepository {

    private final FranchiseRepositoryDb franchiseRepositoryDb;
    private final BranchRepositoryDb branchRepositoryDb;
    private final ObjectMapper mapper;

    @Override
    public Mono<Franchise> createFranchise(Franchise franchise) {
        FranchiseDto franchiseDto = mapper.convertValue(franchise, FranchiseDto.class);
        return franchiseRepositoryDb.save(franchiseDto)
                .onErrorMap(DuplicateKeyException.class, e ->
                        new GenericError(ErrorType.E0001))
                .map(franchiseDto1 -> mapper.convertValue(franchiseDto1, Franchise.class))
                .doOnNext(franchise1 -> log.info("[createFranchise] Saving franchise {}", franchise1.getId()));
    }

    @Override
    public Mono<Franchise> getFranchise(UUID franchiseId) {
        return franchiseRepositoryDb.findById(franchiseId)
                .map(franchise -> mapper.convertValue(franchise, Franchise.class));
    }

    @Override
    public Flux<BranchStockReport> findMostStockedProductByFranchise(UUID franchiseId) {
        return branchRepositoryDb.findMostStockedProductsByFranchise(franchiseId)
                .map(dto -> BranchStockReport.builder()
                        .branchId(dto.getBranchId())
                        .branchName(dto.getBranchName())
                        .mostStockedProduct(MostStockedProductInfo.builder()
                                .productId(dto.getProductId())
                                .productName(dto.getProductName())
                                .stock(dto.getStock())
                                .build())
                        .build())
                .doOnSubscribe(subscription -> log.info("[findMostStockedProductByFranchise] Finding report for franchise {}", franchiseId));
    }
}
