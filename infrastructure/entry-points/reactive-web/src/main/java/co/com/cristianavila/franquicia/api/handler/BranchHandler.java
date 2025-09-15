package co.com.cristianavila.franquicia.api.handler;

import co.com.cristianavila.franquicia.model.branch.Branch;
import co.com.cristianavila.franquicia.usecase.branch.BranchUseCase;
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
public class BranchHandler {

    private final BranchUseCase branchUseCase;
    private final ObjectMapper mapper;

    public Mono<ServerResponse> createBranch(ServerRequest serverRequest) {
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

    public Mono<ServerResponse> updateBranch(ServerRequest serverRequest) {
        String branchIdAsString = serverRequest.pathVariable("branchId");
        UUID branchId = UUID.fromString(branchIdAsString);

        return serverRequest.bodyToMono(JsonNode.class)
                .doOnNext(body -> log.info("Update branch called with id {} and body -> {}", branchId, body))
                .map(body -> mapper.convertValue(body, Branch.class))
                .map(branch -> branch.toBuilder().id(branchId).build())
                .flatMap(branchUseCase::updateBranch)
                .flatMap(branch -> ServerResponse.ok().bodyValue(branch))
                .doOnError(error -> log.error("Error handling request", error));
    }
}