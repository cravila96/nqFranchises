package co.com.cristianavila.franquicia.usecase.branch;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.model.branch.gateways.BranchRepository;
import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.Objects;

@RequiredArgsConstructor
public class BranchUseCase {

    private final BranchRepository branchRepository;

    public Mono<Branch> createBranch(Branch branch) {
        return branchRepository.createBranch(branch);
    }

    public Mono<Branch> updateBranch(Branch branch) {
        return branchRepository.getBranch(branch.getId())
                .switchIfEmpty(Mono.error(() -> new GenericError(ErrorType.E0002)))
                .flatMap(branchDb -> {
                    if (Objects.nonNull(branch.getName())) {
                        branchDb.setName(branch.getName());
                    }
                    return branchRepository.createBranch(branchDb);
                });
    }
}