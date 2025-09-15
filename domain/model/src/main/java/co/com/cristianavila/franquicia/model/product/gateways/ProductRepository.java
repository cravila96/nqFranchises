package co.com.cristianavila.franquicia.model.product.gateways;

import co.com.cristianavila.franquicia.model.product.Product;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ProductRepository {

    Mono<Product> createProduct(Product product);
    Mono<Product> getProduct(UUID productId);
    Mono<Void> deleteProduct(UUID productId);
}
