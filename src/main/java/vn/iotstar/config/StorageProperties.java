package vn.iotstar.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@Data
@ConfigurationProperties("storage")
public class StorageProperties {

	// Thu muc luu file upload (icon category, hinh product)
	private String location = "uploads";
}
