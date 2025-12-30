package com.cjc.app.serviceimpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cjc.app.model.Product;
import com.cjc.app.repository.ProductRepository;
import com.cjc.app.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
     
	   @Autowired
	   private ProductRepository prodrepo;

	   @Override
	   public Product saveProduct(Product product) {
		
		System.out.println("Product In Service Layer :"+product);
		
	    Product dbprod = prodrepo.save(product);
		
		return dbprod;
	}

	@Override
	public Product getProductById(int id) {
		
		if(prodrepo.existsById(id))
		{
			 Product dbproduct = prodrepo.findById(id).get();
			 
			 return dbproduct;
		}
		
		return null;
	}

	@Override
	public List<Product> getProducts() {
		
		List<Product> prodlist = prodrepo.findAll();
		
		return prodlist;
	}

	@Override
	public List<Product> getProductsXml() {
		
		List<Product> list = prodrepo.findAll();
		
		return list;
	}

	@Override
	public String deleteProduct(int id) {
		
		String msg = "";
		
		if(prodrepo.existsById(id))
		{
			prodrepo.deleteById(id);
			msg = "Product Deleted Successfully For Given Id : "+id;
			return msg;
		}
		 msg = "Product Not Found As Given Id : "+id;	
		 return msg;
	}
	
	@Override
	public Product updateProduct(int id, Product product) {
		
		if(prodrepo.existsById(id))
		{
			Product dbproduct = prodrepo.findById(id).get();
			
			dbproduct.setName(product.getName());
			dbproduct.setBrandname(product.getBrandname());
			dbproduct.setPrice(product.getPrice());
			
			Product updatedproduct = prodrepo.save(dbproduct);
			
			return updatedproduct;
		}
		
		return null;
	}
	
	@Override
	public Product editProduct(int id, Product product) {
		
		if(prodrepo.existsById(id))
		{
			Product dbproduct = prodrepo.findById(id).get();
			
			if(product.getName() != null)
			{
				dbproduct.setName(product.getName());
			}
			
			if(product.getBrandname() != null)
			{
				dbproduct.setBrandname(product.getBrandname());
			}
			
			if(product.getPrice() != null)
			{
				dbproduct.setPrice(product.getPrice());
			}
			
			Product saveproduct = prodrepo.save(dbproduct);
			
			return saveproduct;
		}
		
		return null;
	}
}
