package co.com.cristianavila.franquicia.usecase.product;

import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import co.com.cristianavila.franquicia.model.product.Product;
import co.com.cristianavila.franquicia.model.product.gateways.ProductRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;


@RequiredArgsConstructor
public class ProductUseCase {

    private final ProductRepository productRepository;

    public Mono<Product> createProduct(Product product) {
        return productRepository.createProduct(product);
    }

    public Mono<Product> getProduct(UUID productId) {
        return productRepository.getProduct(productId);
    }

    public Mono<Product> updateProduct(Product partialProduct) {
        return getProduct(partialProduct.getId())
                .switchIfEmpty(Mono.error(() -> new GenericError(ErrorType.E0002)))
                .flatMap(product -> {
                    if (!Objects.isNull(partialProduct.getStock())) {
                        product.setStock(partialProduct.getStock());
                    }
                    if (!Objects.isNull(partialProduct.getName())) {
                        product.setName(partialProduct.getName());
                    }
                    return createProduct(product);
                });
    }


    public Mono<Void> deleteProduct(UUID productId) {
        return productRepository.deleteProduct(productId);
    }
}
