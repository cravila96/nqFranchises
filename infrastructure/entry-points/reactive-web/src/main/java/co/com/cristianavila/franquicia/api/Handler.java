package co.com.cristianavila.franquicia.api;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.model.product.Product;
import co.com.cristianavila.franquicia.usecase.branch.BranchUseCase;
import co.com.cristianavila.franquicia.usecase.franchise.FranchiseUseCase;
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
public class Handler {

    private final FranchiseUseCase franchiseUseCase;
    private final BranchUseCase branchUseCase;
    private final ProductUseCase productUseCase;
    private final ObjectMapper mapper;

    public Mono<ServerResponse> createFranchise(ServerRequest serverRequest) {

        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Create franchise called with body {}", body))
                .map(body -> mapper.convertValue(body, Franchise.class))
                .doOnNext(franchise -> log.info(franchise.toString()))
                .flatMap(franchiseUseCase::createFranchise)
                .flatMap(franchise -> {
                    URI location = serverRequest.uriBuilder().fragment(franchise.getId().toString()).build();
                    return ServerResponse.created(location).bodyValue(franchise);
                })
                .doOnError(error -> log.error("Error handling request", error));
    }

    public Mono<ServerResponse> getMostStockedProductsByFranchise(ServerRequest serverRequest) {
        String franchiseIdAsString = serverRequest.pathVariable("franchiseId");
        UUID franchiseId = UUID.fromString(franchiseIdAsString);
        log.info("getMostStockedProductsByFranchise called for franchiseId {}", franchiseId);

        return franchiseUseCase.getMostStockedProductsByFranchise(franchiseId)
                .collectList()
                .flatMap(report -> ServerResponse.ok().bodyValue(report))
                .doOnError(error -> log.error("Error handling getMostStockedProductsByFranchise request", error));
    }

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

    public Mono<ServerResponse> creteBranch(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Create branch for franchise, called with body {}", body))
                .map(body -> mapper.convertValue(body, Branch.class))
                .flatMap(branchUseCase::createBranch)
                .flatMap(branch -> {
                    URI location = serverRequest.uriBuilder().fragment(branch.getId().toString()).build();
                    return ServerResponse.created(location).bodyValue(branch);
                })
                .doOnError(error -> log.error("Error handling request", error));
    }
}
