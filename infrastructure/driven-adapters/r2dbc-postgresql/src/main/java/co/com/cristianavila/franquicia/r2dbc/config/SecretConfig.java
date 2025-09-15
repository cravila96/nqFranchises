package co.com.cristianavila.franquicia.r2dbc.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecretConfig {

    @Value("${db.name}")
    private String dbName;
    @Value("${db.port}")
    private String dbPort;
    @Value("${db.host}")
    private String dbHost;
    @Value("${db.user}")
    private String dbUser;
    @Value("${db.pass}")
    private String dbPass;

    @Bean
    public PostgresqlConnectionProperties postgresqlConnectionProperties() {
        return new PostgresqlConnectionProperties(dbHost, Integer.parseInt(dbPort), dbName, dbUser, dbPass);
    }

}
