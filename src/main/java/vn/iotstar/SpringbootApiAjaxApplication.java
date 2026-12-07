package vn.iotstar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import vn.iotstar.config.StorageProperties;
import vn.iotstar.service.IStorageService;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class SpringbootApiAjaxApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootApiAjaxApplication.class, args);
	}

	// Tao thu muc luu file upload khi khoi dong
	@Bean
	CommandLineRunner init(IStorageService storageService) {
		return (args) -> storageService.init();
	}
}
