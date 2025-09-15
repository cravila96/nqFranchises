package co.com.cristianavila.franquicia.r2dbc.Service;

import co.com.cristianavila.franquicia.model.product.Product;
import co.com.cristianavila.franquicia.model.product.gateways.ProductRepository;
import co.com.cristianavila.franquicia.r2dbc.model.ProductDto;
import co.com.cristianavila.franquicia.r2dbc.repository.ProductRepositoryDb;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class ProductService implements ProductRepository {

    private final ProductRepositoryDb productRepositoryDb;
    private final ObjectMapper mapper;

    @Override
    public Mono<Product> createProduct(Product product) {
        ProductDto dto = mapper.convertValue(product, ProductDto.class);
        return productRepositoryDb.save(dto)
                .map(productDto -> mapper.convertValue(productDto, Product.class));
    }

    @Override
    public Mono<Product> getProduct(UUID productId) {
        return productRepositoryDb.findById(productId)
                .map(productDto -> mapper.convertValue(productDto, Product.class));
    }

    @Override
    public Mono<Void> deleteProduct(UUID productId) {
        return productRepositoryDb.deleteById(productId);
    }
}
