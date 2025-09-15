package co.com.cristianavila.franquicia.config;

import co.com.cristianavila.franquicia.model.branch.gateways.BranchRepository;
import co.com.cristianavila.franquicia.model.franchise.gateways.FranchiseRepository;
import co.com.cristianavila.franquicia.model.product.gateways.ProductRepository;
import co.com.cristianavila.franquicia.usecase.branch.BranchUseCase;
import co.com.cristianavila.franquicia.usecase.franchise.FranchiseUseCase;
import co.com.cristianavila.franquicia.usecase.product.ProductUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
public class UseCasesConfig {

        @Bean
        public FranchiseUseCase franchiseUseCase(FranchiseRepository franchiseRepository) {
                return new FranchiseUseCase(franchiseRepository);
        }

        @Bean
        public BranchUseCase branchUseCase(BranchRepository branchRepository) {
                return new BranchUseCase(branchRepository);
        }

        @Bean
        public ProductUseCase productUseCase(ProductRepository productRepository) {
                return new ProductUseCase(productRepository);
        }
}
