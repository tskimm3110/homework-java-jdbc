package co.istad.jdbc.dao;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Product;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao{

    //Dependency
    private final Connection conn;
    //Dependency Injection
    public ProductDaoImpl(){
        conn = DbConfig.getInstance();
    }
    @Override
    public List<Product> findAll() throws SQLException { // throws for service to handle

        //Create Statement object
        Statement stmt = conn.createStatement();
        final String SQL = """
                SELECT * FROM products
                """;
        ResultSet rs = stmt.executeQuery(SQL);

        //Process ResultSet
        List<Product> products = new ArrayList<>();
        while(rs.next()){
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setDeleted(rs.getBoolean("is_deleted"));
            products.add(product);
        }
        return products;
    }

    @Override
    public Product findProduct(String productName) throws SQLException {
        Statement stmt = conn.createStatement();
        String SQL = "SELECT * FROM products WHERE name = " + "'" + productName + "'";
        ResultSet rs = stmt.executeQuery(SQL);
        Product product = new Product();

        while (rs.next()){
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setDeleted(rs.getBoolean("is_deleted"));
        }
        return product;
    }

    @Override
    public int addNewProduct(Product product) throws SQLException {
        Boolean is_deleted = false;
        final String SQL = """
        INSERT INTO products(code, name, price, qty, is_deleted)
        VALUES (?, ?, ?, ?, ?)
        """;

        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1,product.getCode());
        pstmt.setString(2,product.getName());
        pstmt.setBigDecimal(3,product.getPrice());
        pstmt.setInt(4,product.getQty());
        pstmt.setBoolean(5,product.getDeleted());

        int affectedRow  = pstmt.executeUpdate();
        if(affectedRow>0){
            return 1;
        }
        return 0;
    }

    @Override
    public boolean deleteProduct(String productCode) throws SQLException {
        final String SQL = """
                    DELETE FROM products WHERE code = ?;
                """;
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1,productCode);
        int affectedRow = pstmt.executeUpdate();
        if(affectedRow > 0){
            return true;
        }
        return false;
    }
}
