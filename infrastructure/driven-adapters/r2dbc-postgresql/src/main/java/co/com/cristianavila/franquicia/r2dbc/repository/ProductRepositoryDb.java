package co.com.cristianavila.franquicia.r2dbc.repository;

import co.com.cristianavila.franquicia.r2dbc.model.ProductDto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

public interface ProductRepositoryDb extends ReactiveCrudRepository<ProductDto, UUID> {
}
