package co.com.cristianavila.franquicia.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/franchises"), handler::createFranchise)                .andRoute(POST("/api/branches"), handler::creteBranch)
                .andRoute(POST("/api/products"), handler::createProduct)
                .andRoute(DELETE("/api/products/{productId}"), handler::deleteProduct)
                .andRoute(GET("/api/franchises/{franchiseId}/most-stocked-products"), handler::getMostStockedProductsByFranchise)
                .andRoute(PATCH("/api/products/{productId}"), handler::updateProduct);
    }
}
