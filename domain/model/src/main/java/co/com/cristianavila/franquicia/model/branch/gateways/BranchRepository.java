package co.com.cristianavila.franquicia.model.branch.gateways;

import co.com.cristianavila.franquicia.model.branch.Branch;
import reactor.core.publisher.Mono;

public interface BranchRepository {
    Mono<Branch> createBranch(Branch branch);

}
