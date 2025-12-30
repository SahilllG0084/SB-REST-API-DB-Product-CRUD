package com.cjc.app.model;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Products {
      
	private List<Product> prodlist;

	public List<Product> getProdlist() {
		return prodlist;
	}

	public void setProdlist(List<Product> prodlist) {
		this.prodlist = prodlist;
	}
}
