package co.com.cristianavila.franquicia.usecase.franchise;

import co.com.cristianavila.franquicia.model.branch.BranchStockReport;
import co.com.cristianavila.franquicia.model.branch.MostStockedProductInfo;
import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.model.franchise.gateways.FranchiseRepository;
import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranchiseUseCaseTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private FranchiseUseCase franchiseUseCase;

    private Franchise franchise;
    private BranchStockReport branchStockReport;

    @BeforeEach
    void setUp() {
        franchise = Franchise.builder()
                .id(UUID.randomUUID())
                .name("Franquicia de Prueba")
                .build();

        branchStockReport = BranchStockReport.builder()
                .branchId(UUID.randomUUID())
                .branchName("Sucursal Centro")
                .mostStockedProduct(MostStockedProductInfo.builder()
                        .productId(UUID.randomUUID())
                        .productName("Producto Estrella")
                        .stock(100)
                        .build())
                .build();
    }

    @Test
    @DisplayName("createFranchise should return the saved franchise successfully")
    void createFranchise_success() {
        when(franchiseRepository.createFranchise(any(Franchise.class))).thenReturn(Mono.just(franchise));

        Mono<Franchise> result = franchiseUseCase.createFranchise(franchise);

        StepVerifier.create(result)
                .expectNext(franchise)
                .verifyComplete();
    }

    @Test
    @DisplayName("getMostStockedProductsByFranchise should return report when franchise exists")
    void getMostStockedProductsByFranchise_franchiseExists() {
        when(franchiseRepository.getFranchise(franchise.getId())).thenReturn(Mono.just(franchise));
        when(franchiseRepository.findMostStockedProductByFranchise(franchise.getId()))
                .thenReturn(Flux.just(branchStockReport));

        Flux<BranchStockReport> result = franchiseUseCase.getMostStockedProductsByFranchise(franchise.getId());

        StepVerifier.create(result)
                .expectNext(branchStockReport)
                .verifyComplete();
    }

    @Test
    @DisplayName("getMostStockedProductsByFranchise should return error when franchise does not exist")
    void getMostStockedProductsByFranchise_franchiseNotFound() {
        UUID nonExistentFranchiseId = UUID.randomUUID();
        when(franchiseRepository.getFranchise(nonExistentFranchiseId))
                .thenReturn(Mono.empty());

        Flux<BranchStockReport> result = franchiseUseCase.getMostStockedProductsByFranchise(nonExistentFranchiseId);

        StepVerifier.create(result)
                .expectErrorMatches(throwable ->
                        throwable instanceof GenericError &&
                                ((GenericError) throwable).getErrorType() == ErrorType.E0003)
                .verify();
    }

    @Test
    @DisplayName("updateFranchise should update name and return updated franchise")
    void updateFranchise_success() {
        Franchise updateRequest = Franchise.builder()
                .id(franchise.getId())
                .name("Nueva Franquicia")
                .build();

        Franchise expectedFranchise = franchise.toBuilder()
                .name("Nueva Franquicia")
                .build();

        when(franchiseRepository.getFranchise(franchise.getId())).thenReturn(Mono.just(franchise));
        when(franchiseRepository.createFranchise(any(Franchise.class))).thenReturn(Mono.just(expectedFranchise));

        Mono<Franchise> result = franchiseUseCase.updateFranchise(updateRequest);

        StepVerifier.create(result)
                .assertNext(updated -> assertThat(updated.getName()).isEqualTo("Nueva Franquicia"))
                .verifyComplete();
    }

    @Test
    @DisplayName("updateFranchise should return error when franchise does not exist")
    void updateFranchise_notFound() {
        Franchise updateRequest = Franchise.builder().id(UUID.randomUUID()).name("Franquicia Inexistente").build();
        when(franchiseRepository.getFranchise(updateRequest.getId())).thenReturn(Mono.empty());

        Mono<Franchise> result = franchiseUseCase.updateFranchise(updateRequest);

        StepVerifier.create(result)
                .expectErrorMatches(throwable ->
                        throwable instanceof GenericError && ((GenericError) throwable).getErrorType() == ErrorType.E0002)
                .verify();
    }
}