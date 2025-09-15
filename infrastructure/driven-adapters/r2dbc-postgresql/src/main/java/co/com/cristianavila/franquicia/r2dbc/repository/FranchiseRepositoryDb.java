package co.com.cristianavila.franquicia.r2dbc.repository;

import co.com.cristianavila.franquicia.r2dbc.model.FranchiseDto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

public interface FranchiseRepositoryDb extends ReactiveCrudRepository<FranchiseDto, UUID> {

}
