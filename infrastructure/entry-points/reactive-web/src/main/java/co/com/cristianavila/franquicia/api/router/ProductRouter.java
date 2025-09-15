package co.com.cristianavila.franquicia.api.router;

import co.com.cristianavila.franquicia.api.handler.ProductHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.web.reactive.function.server.RequestPredicates.DELETE;
import static org.springframework.web.reactive.function.server.RequestPredicates.PATCH;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import org.springframework.web.reactive.function.server.RouterFunction;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class ProductRouter {
    @Bean
    public RouterFunction<ServerResponse> productRouterFunction(ProductHandler productHandler) {
        return route(POST("/api/products"), productHandler::createProduct)
                .andRoute(DELETE("/api/products/{productId}"), productHandler::deleteProduct)
                .andRoute(PATCH("/api/products/{productId}"), productHandler::updateProduct);
    }
}