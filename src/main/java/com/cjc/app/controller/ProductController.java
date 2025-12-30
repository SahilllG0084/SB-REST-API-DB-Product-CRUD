package com.cjc.app.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.app.model.Product;
import com.cjc.app.model.Products;
import com.cjc.app.service.ProductService;

@RestController
@RequestMapping(value = "/api")
public class ProductController {
    
	@Autowired
	private ProductService prodserv;
	
	@PostMapping(value = "/addProduct" , produces = {"application/json","application/xml"} , consumes = {"application/json", "application/xml"})
	public Product addProduct(@RequestBody Product product)
	{      
		   System.out.println("Product In Controller Layer :"+product);
		
		   Product savedProduct = prodserv.saveProduct(product);
		  
		   return savedProduct;
	}
	
	@GetMapping(value =  "/getProduct/{id}", produces =  {"application/xml" , "application/json"})
	public Product getProductById(@PathVariable("id") int id)
	{
		 System.out.println("fetching data of given product id :"+id);
		 
		 Product fetchedprod = prodserv.getProductById(id);
		 
		 return fetchedprod;
	}
	
	@GetMapping(value = "/getProducts")
	public List<Product> getProducts()
	{
		List<Product> products = prodserv.getProducts();
		
		return products;
	}
	
	@GetMapping(value = "/getProducts-xml" , produces = {"application/xml"} , consumes = {"application/xml"})
	public Products getProductsXml()
	{
		 List<Product> productsXml = prodserv.getProductsXml();
		 
		 Products prodlist = new Products();
		 
		 prodlist.setProdlist(productsXml);
		 
		 return prodlist;
	}
	
	@DeleteMapping(value = "/deleteProduct/{id}")
	public String deleteProduct(@PathVariable("id") int id)
	{
		 String msg = prodserv.deleteProduct(id);
		 
		 return msg;
	}
	
	@PutMapping(value = "/updateProduct/{id}" , consumes = {"application/xml" , "application/json"} , produces = {"application/json" , "application/xml"})
	public Product updateProduct(@PathVariable ("id")int id , @RequestBody Product product)
	{
		  Product updatedProduct = prodserv.updateProduct(id, product);
		  
		  return updatedProduct;
	}
	
	@PatchMapping(value = "/editProduct/{id}" , consumes = {"application/xml" , "application/json"} , produces = {"application/json" , "application/xml"})
	public Product editProduct(@PathVariable("id") int id , @RequestBody Product product)
	{
	     Product editedProduct = prodserv.editProduct(id , product);
	     
	     return editedProduct;
	}
}
