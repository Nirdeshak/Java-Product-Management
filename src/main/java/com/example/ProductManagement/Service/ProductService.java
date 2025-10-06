package com.example.ProductManagement.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.ProductManagement.entity.Product;
import com.example.ProductManagement.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public List<Product> GetAllProduct() {
        return productRepository.GetAllProduct();
    }

    @Transactional
    public Product GetAllProductById(int pProductId) {
        return productRepository.GetAllProductById(pProductId);
    }

    @Transactional
    public Product InsertProduct(Product product) {
        return productRepository.InsertProduct(
                product.getProductname(),
                product.getProductprice(),
                product.getProductquantity(),
                product.getCreatedby());
    }

    @Transactional
    public Product UpdateProduct(Product product) {
        return productRepository.UpdateProduct(
                product.getProductId(),
                product.getProductname(),
                product.getProductprice(),
                product.getProductquantity(),
                product.getCreatedby());
    }

    @Transactional
    public Integer DeleteProduct(int ProductId) {
        return productRepository.DeleteProduct(ProductId);
    }
}
