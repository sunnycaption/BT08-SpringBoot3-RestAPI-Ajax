package vn.iotstar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

/**
 * Cau hinh Swagger 3 (OpenAPI 3) - truy cap: http://localhost:8088/swagger-ui.html
 */
@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI bt08OpenAPI() {
		return new OpenAPI().info(new Info()
				.title("BT08 - CRUD API Category & Product")
				.description("RESTful API tren Spring Boot 3, tai lieu hoa bang Swagger 3 (springdoc-openapi)")
				.version("1.0.0")
				.contact(new Contact().name("sunnycaption").url("https://github.com/sunnycaption"))
				.license(new License().name("MIT")));
	}
}
