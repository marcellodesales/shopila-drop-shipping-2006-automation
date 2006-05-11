/**
 * 
 */
package com.shopila.ebusiness.model;

import com.shopila.ebusiness.model.Product;

/**
 * @author  Marcello Sales Jr.
 */
public final class ShopilaEbusinessFactory {
	
	private static ShopilaEbusinessFactory singleton;
	
	private ShopilaEbusinessFactory(){
		System.out.println("Creating the factory...");
	}
	
	public static ShopilaEbusinessFactory getInstance(){
		if (singleton == null)
			singleton = new ShopilaEbusinessFactory();
		return singleton;
	}
	
	public Product getNewProduct(){
		return new Product("5523423994");
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ShopilaEbusinessFactory sef = ShopilaEbusinessFactory.getInstance();
		Product p = sef.getNewProduct();
		
		System.out.println(p);

	}
}
