package co.com.cristianavila.franquicia.r2dbc.Service;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.model.branch.gateways.BranchRepository;
import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.r2dbc.model.BranchDto;
import co.com.cristianavila.franquicia.r2dbc.repository.BranchRepositoryDb;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@AllArgsConstructor
public class BranchService implements BranchRepository {

    private final BranchRepositoryDb branchRepositoryDb;
    private final ObjectMapper mapper;

    @Override
    public Mono<Branch> createBranch(Branch branch) {
        BranchDto dto = mapper.convertValue(branch, BranchDto.class);
        return branchRepositoryDb.save(dto)
                .map(branchDto -> mapper.convertValue(branchDto, Branch.class));
    }
}
