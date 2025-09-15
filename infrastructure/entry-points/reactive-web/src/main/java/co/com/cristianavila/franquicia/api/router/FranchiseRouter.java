package co.com.cristianavila.franquicia.api.router;

import co.com.cristianavila.franquicia.api.handler.FranchiseHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.PATCH;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import org.springframework.web.reactive.function.server.RouterFunction;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class FranchiseRouter {
    @Bean
    public RouterFunction<ServerResponse> franchiseRouterFunction(FranchiseHandler franchiseHandler) {
        return route(POST("/api/franchises"), franchiseHandler::createFranchise)
                .andRoute(GET("/api/franchises/{franchiseId}/most-stocked-products"), franchiseHandler::getMostStockedProductsByFranchise)
                .andRoute(PATCH("/api/franchises/{franchiseId}"), franchiseHandler::updateFranchise);
    }
}