package dev.lucasaragao.ordersmessagingservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Orders Messaging Microservice")
                        .description("API para processamento assíncrono de pedidos com RabbitMQ e Postgres")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Lucas Aragão")
                                .email("lucassaragao.dev@gmail.com")
                                .url("https://www.linkedin.com/in/lucas-aragao-dev/")) // Coloque seu link real aqui!
                );
    }
}