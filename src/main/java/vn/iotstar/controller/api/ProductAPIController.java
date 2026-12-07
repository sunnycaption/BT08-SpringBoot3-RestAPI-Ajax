package vn.iotstar.controller.api;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.model.PageResponse;
import vn.iotstar.model.Response;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/product")
@Tag(name = "Product API", description = "CRUD API cho bang Product")
public class ProductAPIController {

	private final IProductService productService;
	private final ICategoryService categoryService;
	private final IStorageService storageService;

	public ProductAPIController(IProductService productService, ICategoryService categoryService,
			IStorageService storageService) {
		this.productService = productService;
		this.categoryService = categoryService;
		this.storageService = storageService;
	}

	@Operation(summary = "Lay tat ca product")
	@GetMapping
	public ResponseEntity<?> getAllProduct() {
		return new ResponseEntity<Response>(new Response(true, "Thành công", productService.findAll()), HttpStatus.OK);
	}

	@Operation(summary = "Tim kiem product theo ten, co phan trang")
	@GetMapping(path = "/search")
	public ResponseEntity<?> searchProduct(@RequestParam(name = "keyword", defaultValue = "") String keyword,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "5") int size) {
		Page<Product> result = productService.findByProductNameContaining(keyword,
				PageRequest.of(Math.max(page, 0), Math.max(size, 1), Sort.by("productId")));
		return new ResponseEntity<Response>(new Response(true, "Thành công", PageResponse.of(result)), HttpStatus.OK);
	}

	@Operation(summary = "Lay tat ca product cua 1 category")
	@GetMapping(path = "/category/{categoryId}")
	public ResponseEntity<?> getProductByCategory(@PathVariable("categoryId") Long categoryId) {
		return new ResponseEntity<Response>(new Response(true, "Thành công", productService.findByCategoryId(categoryId)),
				HttpStatus.OK);
	}

	@Operation(summary = "Lay 1 product theo id")
	@PostMapping(path = "/getProduct")
	public ResponseEntity<?> getProduct(@Validated @RequestParam("id") Long id) {
		Optional<Product> product = productService.findById(id);
		if (product.isPresent()) {
			return new ResponseEntity<Response>(new Response(true, "Thành công", product.get()), HttpStatus.OK);
		}
		return new ResponseEntity<Response>(new Response(false, "Thất bại", null), HttpStatus.NOT_FOUND);
	}

	@Operation(summary = "Them moi product (co upload hinh)")
	@PostMapping(path = "/addProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addProduct(@Validated @RequestParam("productName") String productName,
			@RequestParam("quantity") int quantity,
			@RequestParam("unitPrice") double unitPrice,
			@RequestParam(value = "discount", defaultValue = "0") double discount,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "status", defaultValue = "1") short status,
			@RequestParam("categoryId") Long categoryId,
			@RequestParam(value = "images", required = false) MultipartFile images) {
		if (productName == null || productName.isBlank()) {
			return new ResponseEntity<Response>(new Response(false, "Tên sản phẩm không được rỗng", null),
					HttpStatus.BAD_REQUEST);
		}
		Optional<Category> category = categoryService.findById(categoryId);
		if (category.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Category", null),
					HttpStatus.BAD_REQUEST);
		}
		Product product = new Product();
		product.setProductName(productName.trim());
		product.setQuantity(quantity);
		product.setUnitPrice(unitPrice);
		product.setDiscount(discount);
		product.setDescription(description);
		product.setStatus(status);
		product.setCreateDate(new Date());
		product.setCategory(category.get());
		if (images != null && !images.isEmpty()) {
			String uuString = UUID.randomUUID().toString();
			product.setImages(storageService.getStorageFilename(images, uuString));
			storageService.store(images, product.getImages());
		}
		productService.save(product);
		return new ResponseEntity<Response>(new Response(true, "Thêm thành công", product), HttpStatus.OK);
	}

	@Operation(summary = "Cap nhat product (co the doi hinh)")
	@PutMapping(path = "/updateProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateProduct(@Validated @RequestParam("productId") Long productId,
			@RequestParam("productName") String productName,
			@RequestParam("quantity") int quantity,
			@RequestParam("unitPrice") double unitPrice,
			@RequestParam(value = "discount", defaultValue = "0") double discount,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "status", defaultValue = "1") short status,
			@RequestParam("categoryId") Long categoryId,
			@RequestParam(value = "images", required = false) MultipartFile images) {
		Optional<Product> optProduct = productService.findById(productId);
		if (optProduct.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Product", null),
					HttpStatus.BAD_REQUEST);
		}
		Optional<Category> category = categoryService.findById(categoryId);
		if (category.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Category", null),
					HttpStatus.BAD_REQUEST);
		}
		Product product = optProduct.get();
		product.setProductName(productName.trim());
		product.setQuantity(quantity);
		product.setUnitPrice(unitPrice);
		product.setDiscount(discount);
		product.setDescription(description);
		product.setStatus(status);
		product.setCategory(category.get());
		if (images != null && !images.isEmpty()) {
			storageService.delete(product.getImages());
			String uuString = UUID.randomUUID().toString();
			product.setImages(storageService.getStorageFilename(images, uuString));
			storageService.store(images, product.getImages());
		}
		productService.save(product);
		return new ResponseEntity<Response>(new Response(true, "Cập nhật thành công", product), HttpStatus.OK);
	}

	@Operation(summary = "Xoa product theo id")
	@DeleteMapping(path = "/deleteProduct")
	public ResponseEntity<?> deleteProduct(@Validated @RequestParam("productId") Long productId) {
		Optional<Product> optProduct = productService.findById(productId);
		if (optProduct.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Product", null),
					HttpStatus.BAD_REQUEST);
		}
		storageService.delete(optProduct.get().getImages());
		productService.deleteById(productId);
		return new ResponseEntity<Response>(new Response(true, "Xóa thành công", optProduct.get()), HttpStatus.OK);
	}
}
