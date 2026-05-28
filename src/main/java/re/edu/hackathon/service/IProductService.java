package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import re.edu.hackathon.dto.request.ProductCreateDTO;
import re.edu.hackathon.dto.request.ProductPathDTO;
import re.edu.hackathon.dto.request.ProductUpdateDTO;
import re.edu.hackathon.entity.Product;

public interface IProductService {
    Page<Product> getAllProducts(String keyword, Pageable pageable);
    ResponseEntity<Product> getProductById(Long id);
    ResponseEntity<Product> createProduct(ProductCreateDTO productCreateDTO);
    ResponseEntity<Void> deleteProduct(Long id);
    ResponseEntity<Product> updateProduct(Long id, ProductUpdateDTO productUpdateDTO);
    ResponseEntity<Product> editProduct(Long id, ProductPathDTO productPathDTO);
}