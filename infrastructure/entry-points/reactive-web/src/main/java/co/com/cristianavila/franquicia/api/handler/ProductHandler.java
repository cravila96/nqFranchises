package co.com.cristianavila.franquicia.api.handler;

import co.com.cristianavila.franquicia.model.product.Product;
import co.com.cristianavila.franquicia.usecase.product.ProductUseCase;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.UUID;

import static org.springframework.web.reactive.function.server.ServerResponse.noContent;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductHandler {

    private final ProductUseCase productUseCase;
    private final ObjectMapper mapper;

    public Mono<ServerResponse> createProduct(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Create product called with body {}", body))
                .map(body -> mapper.convertValue(body, Product.class))
                .doOnNext(franchise -> log.info(franchise.toString()))
                .flatMap(productUseCase::createProduct)
                .flatMap(product -> {
                    URI location = serverRequest.uriBuilder().fragment(product.getId().toString()).build();
                    return ServerResponse.created(location).bodyValue(product);
                })
                .doOnError(error -> log.error("Error handling request", error));
    }

    public Mono<ServerResponse> deleteProduct(ServerRequest serverRequest) {
        String productIdAsString = serverRequest.pathVariable("productId");
        UUID productId = UUID.fromString(productIdAsString);
        log.info("Delete product called with id {}", productId);

        return productUseCase.deleteProduct(productId)
                .then(noContent().build())
                .doOnError(error -> log.error("Error handling request", error));
    }

    public Mono<ServerResponse> updateProduct(ServerRequest serverRequest) {
        String productIdAsString = serverRequest.pathVariable("productId");
        UUID productId = UUID.fromString(productIdAsString);

        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Update product called with id {} and body -> {}", productId, body))
                .map(body -> mapper.convertValue(body, Product.class))
                .map(product -> product.toBuilder().id(productId).build())
                .flatMap(productUseCase::updateProduct)
                .flatMap(product ->  ServerResponse.ok().bodyValue(product))
                .doOnError(error -> log.error("Error handling request", error));
    }
}