package com.example.ProductManagement.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQueries;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Product")

@NamedStoredProcedureQueries({
                @NamedStoredProcedureQuery(name = "Product.GetAllProduct", procedureName = "GetAllProduct", resultClasses = Product.class),

                @NamedStoredProcedureQuery(name = "Product.GetAllProductById", procedureName = "GetAllProductById", parameters = {
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductId"), type = Integer.class)
                }, resultClasses = Product.class),

                @NamedStoredProcedureQuery(name = "Product.InsertProduct", procedureName = "InsertProduct", parameters = {
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductName"), type = String.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductPrice"), type = Double.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductQuantity"), type = Integer.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pCreatedBy"), type = Long.class)
                }, resultClasses = Product.class),

                @NamedStoredProcedureQuery(name = "Product.UpdateProduct", procedureName = "UpdateProduct", parameters = {
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductId"), type = Integer.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductName"), type = String.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductPrice"), type = Double.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductQuantity"), type = Integer.class),
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pCreatedBy"), type = Long.class)
                }, resultClasses = Product.class),

                @NamedStoredProcedureQuery(name = "Product.DeleteProduct", procedureName = "DeleteProduct", parameters = {
                                @StoredProcedureParameter(mode = ParameterMode.IN, name = ("pProductId"), type = Integer.class)
                }, resultClasses = Integer.class)
})

public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ProductId")
        private int productId;
        @Column(name = "ProductName")
        private String productname;
        @Column(name = "ProductPrice")
        private double productprice;
        @Column(name = "ProductQuantity")
        private int productquantity;
        @Column(name = "CreatedBy")
        private long createdby;
        @Column(name = "CreatedOn")
        private LocalDate createdon;

}
