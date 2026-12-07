package vn.iotstar.controller.api;

import java.io.IOException;
import java.nio.file.Files;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import vn.iotstar.exception.StorageFileNotFoundException;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping("/api/images")
@Tag(name = "Image API", description = "Doc file hinh da upload")
public class ImageAPIController {

	private final IStorageService storageService;

	public ImageAPIController(IStorageService storageService) {
		this.storageService = storageService;
	}

	@Operation(summary = "Lay file hinh theo ten")
	@GetMapping("/{filename:.+}")
	public ResponseEntity<Resource> serveFile(@PathVariable String filename) throws IOException {
		Resource file = storageService.loadAsResource(filename);
		String contentType = Files.probeContentType(storageService.load(filename));
		return ResponseEntity.ok()
				.contentType(contentType != null ? MediaType.parseMediaType(contentType) : MediaType.APPLICATION_OCTET_STREAM)
				.header(HttpHeaders.CACHE_CONTROL, "max-age=3600")
				.body(file);
	}

	@ExceptionHandler(StorageFileNotFoundException.class)
	public ResponseEntity<?> handleNotFound(StorageFileNotFoundException exc) {
		return ResponseEntity.notFound().build();
	}
}
