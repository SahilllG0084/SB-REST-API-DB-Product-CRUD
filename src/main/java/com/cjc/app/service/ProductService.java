package com.cjc.app.service;

import java.util.List;
import com.cjc.app.model.Product;

public interface ProductService {

  Product saveProduct(Product product);

  Product getProductById(int id);

  List<Product> getProducts();

  List<Product> getProductsXml();

  String deleteProduct(int id);

  Product updateProduct(int id, Product product);

  Product editProduct(int id, Product product);
   
}
