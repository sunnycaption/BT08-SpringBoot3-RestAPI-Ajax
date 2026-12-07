package vn.iotstar.controller.api;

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
import vn.iotstar.model.PageResponse;
import vn.iotstar.model.Response;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/category")
@Tag(name = "Category API", description = "CRUD API cho bang Category")
public class CategoryAPIController {

	private final ICategoryService categoryService;
	private final IStorageService storageService;

	public CategoryAPIController(ICategoryService categoryService, IStorageService storageService) {
		this.categoryService = categoryService;
		this.storageService = storageService;
	}

	@Operation(summary = "Lay tat ca category")
	@GetMapping
	public ResponseEntity<?> getAllCategory() {
		return new ResponseEntity<Response>(new Response(true, "Thành công", categoryService.findAll()), HttpStatus.OK);
	}

	@Operation(summary = "Tim kiem category theo ten, co phan trang")
	@GetMapping(path = "/search")
	public ResponseEntity<?> searchCategory(@RequestParam(name = "keyword", defaultValue = "") String keyword,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "5") int size) {
		Page<Category> result = categoryService.findByCategoryNameContaining(keyword,
				PageRequest.of(Math.max(page, 0), Math.max(size, 1), Sort.by("categoryId")));
		return new ResponseEntity<Response>(new Response(true, "Thành công", PageResponse.of(result)), HttpStatus.OK);
	}

	@Operation(summary = "Lay 1 category theo id")
	@PostMapping(path = "/getCategory")
	public ResponseEntity<?> getCategory(@Validated @RequestParam("id") Long id) {
		Optional<Category> category = categoryService.findById(id);
		if (category.isPresent()) {
			return new ResponseEntity<Response>(new Response(true, "Thành công", category.get()), HttpStatus.OK);
		}
		return new ResponseEntity<Response>(new Response(false, "Thất bại", null), HttpStatus.NOT_FOUND);
	}

	@Operation(summary = "Them moi category (co upload icon)")
	@PostMapping(path = "/addCategory", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addCategory(@Validated @RequestParam("categoryName") String categoryName,
			@RequestParam(value = "icon", required = false) MultipartFile icon) {
		if (categoryName == null || categoryName.isBlank()) {
			return new ResponseEntity<Response>(new Response(false, "Tên category không được rỗng", null),
					HttpStatus.BAD_REQUEST);
		}
		Optional<Category> optCategory = categoryService.findByCategoryName(categoryName.trim());
		if (optCategory.isPresent()) {
			return new ResponseEntity<Response>(new Response(false, "Category này đã tồn tại trong hệ thống", null),
					HttpStatus.BAD_REQUEST);
		}
		Category category = new Category();
		category.setCategoryName(categoryName.trim());
		if (icon != null && !icon.isEmpty()) {
			String uuString = UUID.randomUUID().toString();
			category.setIcon(storageService.getStorageFilename(icon, uuString));
			storageService.store(icon, category.getIcon());
		}
		categoryService.save(category);
		return new ResponseEntity<Response>(new Response(true, "Thêm thành công", category), HttpStatus.OK);
	}

	@Operation(summary = "Cap nhat category (co the doi icon)")
	@PutMapping(path = "/updateCategory", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateCategory(@Validated @RequestParam("categoryId") Long categoryId,
			@Validated @RequestParam("categoryName") String categoryName,
			@RequestParam(value = "icon", required = false) MultipartFile icon) {
		Optional<Category> optCategory = categoryService.findById(categoryId);
		if (optCategory.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Category", null),
					HttpStatus.BAD_REQUEST);
		}
		Optional<Category> sameName = categoryService.findByCategoryName(categoryName.trim());
		if (sameName.isPresent() && !sameName.get().getCategoryId().equals(categoryId)) {
			return new ResponseEntity<Response>(new Response(false, "Tên category đã được sử dụng", null),
					HttpStatus.BAD_REQUEST);
		}
		Category category = optCategory.get();
		category.setCategoryName(categoryName.trim());
		if (icon != null && !icon.isEmpty()) {
			storageService.delete(category.getIcon());
			String uuString = UUID.randomUUID().toString();
			category.setIcon(storageService.getStorageFilename(icon, uuString));
			storageService.store(icon, category.getIcon());
		}
		categoryService.save(category);
		return new ResponseEntity<Response>(new Response(true, "Cập nhật thành công", category), HttpStatus.OK);
	}

	@Operation(summary = "Xoa category theo id")
	@DeleteMapping(path = "/deleteCategory")
	public ResponseEntity<?> deleteCategory(@Validated @RequestParam("categoryId") Long categoryId) {
		Optional<Category> optCategory = categoryService.findById(categoryId);
		if (optCategory.isEmpty()) {
			return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Category", null),
					HttpStatus.BAD_REQUEST);
		}
		storageService.delete(optCategory.get().getIcon());
		categoryService.deleteById(categoryId);
		return new ResponseEntity<Response>(new Response(true, "Xóa thành công", optCategory.get()), HttpStatus.OK);
	}
}
