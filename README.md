# BT08 – CRUD API Category/Product trên Spring Boot 3 + Swagger 3 + AJAX

Bài tập cá nhân – môn Lập trình Web (WEPR330479), Bài tập 08.

| Mục | Nội dung | Vị trí trong code |
|-----|----------|-------------------|
| 2 | Hướng dẫn CRUD API Category trên Spring Boot 3 (upload icon, `Response`, `ResponseEntity`) | `entity`, `repository`, `service`, `controller/api/CategoryAPIController` |
| 3 | Swagger 3 (springdoc-openapi) | `pom.xml`, `config/OpenApiConfig`, `@Tag`/`@Operation` trên các API |
| 4 | Viết API và render bằng AJAX cho CRUD bảng **Product** và **Category** | `controller/api/ProductAPIController`, `controller/HomeController`, `templates/*.html` |

## Công nghệ
- Java 17, Spring Boot 3.2.5 (Web, Data JPA, Validation, Thymeleaf)
- springdoc-openapi-starter-webmvc-ui 2.5.0 (Swagger 3)
- commons-io (đặt tên file upload), Lombok
- H2 in-memory (mặc định, chạy được ngay) – có sẵn cấu hình SQL Server (đang comment trong `application.properties`)
- jQuery AJAX + Bootstrap 5 (giao diện)

## Chạy project
```bash
mvn spring-boot:run
```
| Địa chỉ | Chức năng |
|---------|-----------|
| http://localhost:8088/ | Trang chủ |
| http://localhost:8088/categories | CRUD Category bằng AJAX (tìm kiếm + phân trang) |
| http://localhost:8088/products | CRUD Product bằng AJAX (tìm kiếm + phân trang) |
| http://localhost:8088/swagger-ui.html | Swagger 3 UI |
| http://localhost:8088/v3/api-docs | OpenAPI JSON |
| http://localhost:8088/h2-console | H2 console (JDBC URL `jdbc:h2:mem:bt08db`, user `sa`) |

## Danh sách API
Tất cả API trả về đối tượng `Response { status, message, body }`.

### Category – `/api/category`
| Method | URL | Tham số |
|--------|-----|---------|
| GET | `/api/category` | – |
| GET | `/api/category/search` | `keyword`, `page`, `size` |
| POST | `/api/category/getCategory` | `id` |
| POST | `/api/category/addCategory` (multipart) | `categoryName`, `icon` (file) |
| PUT | `/api/category/updateCategory` (multipart) | `categoryId`, `categoryName`, `icon` (file) |
| DELETE | `/api/category/deleteCategory` | `categoryId` |

### Product – `/api/product`
| Method | URL | Tham số |
|--------|-----|---------|
| GET | `/api/product` | – |
| GET | `/api/product/search` | `keyword`, `page`, `size` |
| GET | `/api/product/category/{categoryId}` | – |
| POST | `/api/product/getProduct` | `id` |
| POST | `/api/product/addProduct` (multipart) | `productName`, `quantity`, `unitPrice`, `discount`, `description`, `status`, `categoryId`, `images` (file) |
| PUT | `/api/product/updateProduct` (multipart) | `productId` + các tham số như trên |
| DELETE | `/api/product/deleteProduct` | `productId` |

### Hình ảnh – `GET /api/images/{filename}`
Trả về file đã upload (lưu trong thư mục `uploads/`).

## Cấu trúc
```
src/main/java/vn/iotstar
├── SpringbootApiAjaxApplication.java
├── config        (StorageProperties, OpenApiConfig)
├── controller    (HomeController – trả view Thymeleaf)
│   └── api       (CategoryAPIController, ProductAPIController, ImageAPIController)
├── entity        (Category, Product)
├── exception     (StorageException, StorageFileNotFoundException)
├── model         (Response, PageResponse)
├── repository    (CategoryRepository, ProductRepository)
└── service       (ICategoryService, IProductService, IStorageService)
    └── impl
src/main/resources
├── application.properties, data.sql
└── templates     (index.html, category.html, product.html)
```
