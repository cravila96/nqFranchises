package co.com.cristianavila.franquicia.usecase.product;

import co.com.cristianavila.franquicia.model.franchise.util.ErrorType;
import co.com.cristianavila.franquicia.model.franchise.util.GenericError;
import co.com.cristianavila.franquicia.model.product.Product;
import co.com.cristianavila.franquicia.model.product.gateways.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductUseCase productUseCase;

    private Product product;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(UUID.randomUUID())
                .branchId(UUID.randomUUID())
                .name("Café Latte")
                .stock(100)
                .build();
    }

    @Test
    @DisplayName("createProduct should return the saved product successfully")
    void createProduct_success() {
        when(productRepository.createProduct(any(Product.class))).thenReturn(Mono.just(product));

        Mono<Product> result = productUseCase.createProduct(product);

        StepVerifier.create(result)
                .expectNext(product)
                .verifyComplete();
    }

    @Test
    @DisplayName("deleteProduct should complete successfully when product exists")
    void deleteProduct_success() {
        when(productRepository.deleteProduct(any(UUID.class))).thenReturn(Mono.empty());

        Mono<Void> result = productUseCase.deleteProduct(product.getId());

        StepVerifier.create(result)
                .verifyComplete();
    }

    @Test
    @DisplayName("updateProduct should update all fields and return the updated product")
    void updateProduct_success() {
        Product partialUpdate = Product.builder()
                .id(product.getId())
                .name("Café Americano")
                .stock(200)
                .build();

        Product expectedProduct = product.toBuilder()
                .name("Café Americano")
                .stock(200)
                .build();

        when(productRepository.getProduct(product.getId())).thenReturn(Mono.just(product));
        when(productRepository.createProduct(any(Product.class))).thenReturn(Mono.just(expectedProduct));

        Mono<Product> result = productUseCase.updateProduct(partialUpdate);

        StepVerifier.create(result)
                .assertNext(updatedProduct -> {
                    assertThat(updatedProduct.getName()).isEqualTo("Café Americano");
                    assertThat(updatedProduct.getStock()).isEqualTo(200);
                })
                .verifyComplete();
    }

    @Test
    @DisplayName("updateProduct should only update non-null fields")
    void updateProduct_partialUpdate() {
        Product partialUpdate = Product.builder()
                .id(product.getId())
                .stock(150)
                .build();

        Product expectedProduct = product.toBuilder().stock(150).build();

        when(productRepository.getProduct(product.getId())).thenReturn(Mono.just(product));
        when(productRepository.createProduct(any(Product.class))).thenReturn(Mono.just(expectedProduct));

        Mono<Product> result = productUseCase.updateProduct(partialUpdate);

        StepVerifier.create(result)
                .assertNext(updatedProduct -> {
                    assertThat(updatedProduct.getName()).isEqualTo(product.getName());
                    assertThat(updatedProduct.getStock()).isEqualTo(150);
                })
                .verifyComplete();
    }

    @Test
    @DisplayName("updateProduct should return error when product does not exist")
    void updateProduct_productNotFound() {
        Product partialUpdate = Product.builder().id(UUID.randomUUID()).name("Producto Inexistente").build();
        when(productRepository.getProduct(partialUpdate.getId())).thenReturn(Mono.empty());

        Mono<Product> result = productUseCase.updateProduct(partialUpdate);

        StepVerifier.create(result)
                .expectErrorMatches(throwable ->
                        throwable instanceof GenericError &&
                                ((GenericError) throwable).getErrorType() == ErrorType.E0002)
                .verify();
    }
}