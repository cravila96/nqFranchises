package co.com.cristianavila.franquicia.api.router;

import co.com.cristianavila.franquicia.api.handler.BranchHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.web.reactive.function.server.RequestPredicates.PATCH;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import org.springframework.web.reactive.function.server.RouterFunction;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class BranchRouter {
    @Bean
    public RouterFunction<ServerResponse> branchRouterFunction(BranchHandler branchHandler) {
        return route(POST("/api/branches"), branchHandler::createBranch)
                .andRoute(PATCH("/api/branches/{branchId}"), branchHandler::updateBranch);
    }
}