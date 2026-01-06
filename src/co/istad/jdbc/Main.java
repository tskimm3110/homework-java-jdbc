package co.istad.jdbc;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.dao.ProductDao;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.util.ViewUtil;
import org.postgresql.shaded.com.ongres.stringprep.Tables;

import javax.swing.text.View;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Init connection
        DbConfig.init();
        ProductService productService = new ProductServiceImpl();

       do{
           ViewUtil.printMenu();
           int option = InputUtil.getInteger("Enter Menu : ");
           switch (option){
               case 1 -> {
                   try  {
                       List<Product> productList = productService.findAll();
                       ViewUtil.printProductList(productList);
                   }catch (RuntimeException e){
                       ViewUtil.printHeader(e.getMessage());
                   }
               }
               case 2 -> {
                   String productName = InputUtil.getText("Enter Product Name : ");
                   try  {
                      Product product = productService.findProduct(productName);
                      ViewUtil.printProduct(product);
                   }catch (RuntimeException e){
                       ViewUtil.printHeader(e.getMessage());
                   }
               }
               case 3 -> {
                   String productName = InputUtil.getText("Enter Product Name : ");
                   String productCode = InputUtil.getText("Enter Product Code : ");
                   Integer productQty = InputUtil.getInteger("Enter Product Qty : ");
                   BigDecimal productPrice = BigDecimal.valueOf(InputUtil.getDouble("Enter Product Price : "));
                   Product p = new Product(false,productQty,productPrice,productName,productCode);
                    try {
                        productService.addNewProduct(p);
                    }catch (RuntimeException e){
                        ViewUtil.printHeader(e.getMessage());
                    }
               }
               case 4 -> System.out.println("Update");
               case 5 -> {
                   String productCode = InputUtil.getText("Enter Product Code : ");
                   try  {
                       if(productService.deleteProduct(productCode)){
                           System.out.println("Product Deleted Successfully!");
                       }else {
                           System.out.println("Failed To Deleted The Product!");
                       }
                   }catch (RuntimeException e){
                       ViewUtil.printHeader(e.getMessage());
                   }
               }
               case 0 -> System.exit(0);
               default -> System.out.println("Invalid Menu..!");
           }
       }while (true);


    }
}