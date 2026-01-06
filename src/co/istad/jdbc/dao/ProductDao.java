package co.istad.jdbc.dao;

import co.istad.jdbc.model.Product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.LongStream;

public interface ProductDao {
    //1. Operation : Read All Records From Database
    //2. Expected Return value?
    //3. Parameters?

    List<Product> findAll()  throws SQLException;
    Product findProduct(String productName)  throws SQLException;
    int addNewProduct(Product product)  throws SQLException;
    boolean deleteProduct(String productCode) throws SQLException;
}
