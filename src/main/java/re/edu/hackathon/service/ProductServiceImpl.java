package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.ProductCreateDTO;
import re.edu.hackathon.dto.request.ProductPathDTO;
import re.edu.hackathon.dto.request.ProductUpdateDTO;
import re.edu.hackathon.entity.Product;
import re.edu.hackathon.entity.Status;
import re.edu.hackathon.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    @Override
    public Page<Product> getAllProducts(String keyword, Pageable pageable) {
        return productRepository.searchProducts(keyword, pageable);
    }

    @Override
    public ResponseEntity<Product> getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null || product.isDeleted()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @Override
    public ResponseEntity<Product> createProduct(ProductCreateDTO dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .sku(dto.getSku())
                .quantity(dto.getQuantity())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .brand(dto.getBrand())
                .status(Status.ACTIVE)
                .isDeleted(false)
                .build();

        return ResponseEntity.ok(productRepository.save(product));
    }

    @Override
    public ResponseEntity<Void> deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null || product.isDeleted()) {
            return ResponseEntity.notFound().build();
        }

        product.setDeleted(true);
        product.setStatus(Status.DELETED);
        productRepository.save(product);

        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Product> updateProduct(Long id, ProductUpdateDTO dto) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null || product.isDeleted()) {
            return ResponseEntity.notFound().build();
        }

        product.setName(dto.getName());
        product.setSku(dto.getSku());
        product.setQuantity(dto.getQuantity());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setCategory(dto.getCategory());
        product.setBrand(dto.getBrand());

        return ResponseEntity.ok(productRepository.save(product));
    }

    @Override
    public ResponseEntity<Product> editProduct(Long id, ProductPathDTO dto) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null || product.isDeleted()) {
            return ResponseEntity.notFound().build();
        }

        if (dto.getName() != null) product.setName(dto.getName());
        if (dto.getSku() != null) product.setSku(dto.getSku());
        if (dto.getQuantity() != 0) product.setQuantity(dto.getQuantity());
        if (dto.getPrice() != 0) product.setPrice(dto.getPrice());
        if (dto.getDescription() != null) product.setDescription(dto.getDescription());
        if (dto.getCategory() != null) product.setCategory(dto.getCategory());
        if (dto.getBrand() != null) product.setBrand(dto.getBrand());

        return ResponseEntity.ok(productRepository.save(product));
    }
}