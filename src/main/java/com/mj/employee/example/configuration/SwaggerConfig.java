package com.mj.employee.example.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("dev")
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("Employee microservice APIs Documentation")
                        .version("1.0.0")
                        .description("Demonstrates HTTP client approaches in Spring Boot")
                        .contact(new Contact()
                                .name("Montasser Jamal")
                                .email("https://github.com/montasersobaih")
                                .url("montaser.jjs@proton.me")
                        )
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")
                        )
                );
    }
}
