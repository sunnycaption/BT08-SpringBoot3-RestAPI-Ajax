package vn.iotstar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.iotstar.entity.Category;

public interface ICategoryService {

	List<Category> findAll();

	Optional<Category> findById(Long id);

	Optional<Category> findByCategoryName(String name);

	List<Category> findByCategoryNameContaining(String name);

	Page<Category> findByCategoryNameContaining(String name, Pageable pageable);

	<S extends Category> S save(S entity);

	void deleteById(Long id);

	long count();
}
