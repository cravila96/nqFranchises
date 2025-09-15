package co.com.cristianavila.franquicia.usecase.branch;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.model.branch.gateways.BranchRepository;
import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BranchUseCaseTest {

    @Mock
    private BranchRepository repository;

    @InjectMocks
    private BranchUseCase branchUseCase;

    private Branch branch;

    @BeforeEach
    void setUp() {
        branch = Branch.builder()
                .id(UUID.randomUUID())
                .franchiseId(UUID.randomUUID())
                .name("Sucursal Norte")
                .build();
    }

    @Test
    @DisplayName("createBranch should return the saved branch successfully")
    void createBranch_success() {
        when(repository.createBranch(any(Branch.class))).thenReturn(Mono.just(branch));

        Mono<Branch> result = branchUseCase.createBranch(branch);

        StepVerifier.create(result)
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    @DisplayName("updateBranch should update name and return updated branch")
    void updateBranch_success() {
        Branch updateRequest = Branch.builder()
                .id(branch.getId())
                .name("Sucursal Sur")
                .build();

        Branch expectedBranch = branch.toBuilder()
                .name("Sucursal Sur")
                .build();

        when(repository.getBranch(branch.getId())).thenReturn(Mono.just(branch));
        when(repository.createBranch(any(Branch.class))).thenReturn(Mono.just(expectedBranch));

        Mono<Branch> result = branchUseCase.updateBranch(updateRequest);

        StepVerifier.create(result)
                .assertNext(updated -> assertThat(updated.getName()).isEqualTo("Sucursal Sur"))
                .verifyComplete();
    }

    @Test
    @DisplayName("updateBranch should return error when branch does not exist")
    void updateBranch_notFound() {
        Branch updateRequest = Branch.builder().id(UUID.randomUUID()).name("Sucursal Inexistente").build();
        when(repository.getBranch(updateRequest.getId())).thenReturn(Mono.empty());

        Mono<Branch> result = branchUseCase.updateBranch(updateRequest);

        StepVerifier.create(result)
                .expectErrorMatches(throwable ->
                        throwable instanceof GenericError && ((GenericError) throwable).getErrorType() == ErrorType.E0002)
                .verify();
    }
}