package co.istad.jdbc.service;

import co.istad.jdbc.model.Product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public interface ProductService {
    List<Product> findAll()  ;
    void addNewProduct(Product product)  ;
    Product findProduct(String productName);
    boolean deleteProduct(String productCode) ;
}
