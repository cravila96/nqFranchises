package co.com.cristianavila.franquicia.api.handler;

import co.com.cristianavila.franquicia.model.franchise.Franchise;
import co.com.cristianavila.franquicia.usecase.franchise.FranchiseUseCase;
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

@Slf4j
@Component
@RequiredArgsConstructor
public class FranchiseHandler {

    private final FranchiseUseCase franchiseUseCase;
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

    public Mono<ServerResponse> updateFranchise(ServerRequest serverRequest) {
        String franchiseIdAsString = serverRequest.pathVariable("franchiseId");
        UUID franchiseId = UUID.fromString(franchiseIdAsString);

        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Update franchise called with id {} and body -> {}", franchiseId, body))
                .map(body -> mapper.convertValue(body, Franchise.class))
                .map(franchise -> franchise.toBuilder().id(franchiseId).build())
                .flatMap(franchiseUseCase::updateFranchise)
                .flatMap(franchise -> ServerResponse.ok().bodyValue(franchise))
                .doOnError(error -> log.error("Error handling request", error));
    }
}