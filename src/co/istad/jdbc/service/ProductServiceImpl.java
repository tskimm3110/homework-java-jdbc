package co.istad.jdbc.service;

import co.istad.jdbc.dao.ProductDao;
import co.istad.jdbc.dao.ProductDaoImpl;
import co.istad.jdbc.model.Product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService{
    private final ProductDao productDao;
    public ProductServiceImpl(){
        productDao = new ProductDaoImpl();
    }
    @Override
    public List<Product> findAll() {
        try {
            return productDao.findAll();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addNewProduct(Product product) {
        try {
            int affectedRow = productDao.addNewProduct(product);
            if(affectedRow>0){
                System.out.println("Product Added Successfully!");
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product findProduct(String productName) {
        try {
            Product product = productDao.findProduct(productName);
            return product;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteProduct(String productCode) {
        try{
            if(productDao.deleteProduct(productCode)){
                return true;
            }
        }catch (SQLException e ){
            throw new RuntimeException(e);
        }
        return false;
    }
}
