package co.com.cristianavila.franquicia.usecase.branch;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.model.branch.gateways.BranchRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BranchUseCase {

    private final BranchRepository repository;

    public Mono<Branch> createBranch(Branch branch){
        return repository.createBranch(branch);
    }
}
