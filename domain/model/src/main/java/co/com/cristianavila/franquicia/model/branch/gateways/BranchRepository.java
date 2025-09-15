package co.com.cristianavila.franquicia.model.branch.gateways;

import java.util.UUID;

import co.com.cristianavila.franquicia.model.branch.Branch;
import reactor.core.publisher.Mono;

public interface BranchRepository {
    Mono<Branch> createBranch(Branch branch);
    Mono<Branch> getBranch(UUID branchId);
}