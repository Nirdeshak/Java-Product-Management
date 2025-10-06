package com.example.ProductManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.example.ProductManagement.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Procedure(name = "Product.GetAllProduct")
    List<Product> GetAllProduct();

    @Procedure(name = "Product.GetAllProductById")
    Product GetAllProductById(@Param("pProductId") Integer ProductId);

    @Procedure(name = "Product.InsertProduct")
    Product InsertProduct(
            @Param("pProductName") String ProductName,
            @Param("pProductPrice") Double ProductPrice,
            @Param("pProductQuantity") Integer ProductQuantity,
            @Param("pCreatedBy") Long CreatedBy);

    @Procedure(name = "Product.UpdateProduct")
    Product UpdateProduct(
            @Param("pProductId") Integer ProductId,
            @Param("pProductName") String ProductName,
            @Param("pProductPrice") Double ProductPrice,
            @Param("pProductQuantity") Integer ProductQuantity,
            @Param("pCreatedBy") Long CreatedBy);

    @Procedure(name = "Product.DeleteProduct")
    Integer DeleteProduct(@Param("pProductId") Integer ProductId);
}
