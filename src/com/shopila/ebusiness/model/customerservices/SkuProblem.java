package com.shopila.ebusiness.model.customerservices;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.shopila.ebusiness.model.crawler.amazon.AmazonProduct;
import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;

public final class SkuProblem {
	
	private final String skuShopila;
	private String skuUpc;
	private String cause;
	private String date;
	private boolean isRegistered;
	private DatabaseLayer shopilaDL;
	
	@Override
	public boolean equals(Object obj) {
		return ((SkuProblem)obj).skuUpc.equalsIgnoreCase(this.skuUpc);
	}
	
	@Override
	public int hashCode() {
		final int PRIME = 23;
		int result = 1;
		result = PRIME * result + this.skuUpc.hashCode();
		return result;
	}
	
	public SkuProblem(String skuNumber, String reason, String date){
		try {
			this.shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 		
		this.skuShopila = skuNumber;
		this.cause = reason;
		this.date = date;
		this.retriveSkuUpcNumber();
	}
	
	public String getReason(){
		return this.cause;
	}
	
	public String getDateAdded(){
		return this.date;
	}
		
	public String getSkuUpcNumber(){
		return this.skuUpc;
	}
	
	private void retriveSkuUpcNumber(){
		try {			
			//ResultSet ebayRS = shopilaDL.select("SELECT SKU_UPC FROM SHOPILA_PRODUCTS_ERRORS WHERE SKU_UPC='"+this.skuUpc+"'");
			String skuFixed = AmazonProduct.getSkuFixed(this.skuShopila);
			ResultSet ebayRS = this.shopilaDL.select("SELECT SHOPILA_PRODUCTS.SKU_UPC, SHOPILA_PRODUCTS_ERRORS.CAUSE, SHOPILA_PRODUCTS_ERRORS.DATE_ADDED FROM SHOPILA_PRODUCTS LEFT JOIN SHOPILA_PRODUCTS_ERRORS ON (SHOPILA_PRODUCTS_ERRORS.SKU_UPC = SHOPILA_PRODUCTS.SKU_UPC) WHERE SKU='"+skuFixed+"'");
			if (ebayRS.getFetchSize() == 1){
				ebayRS.next();				
				String causeDb = ebayRS.getString("CAUSE");
				String dateDb = ebayRS.getString("DATE_ADDED");
				if (causeDb != null && !causeDb.equals(""))
					this.isRegistered = true;
				this.cause = (causeDb == null || causeDb.equals("")) ? this.cause : causeDb;
				this.date = (dateDb == null || dateDb.equals("")) ? this.date : dateDb;
				this.skuUpc = ebayRS.getString("SKU_UPC");
			} 

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}
	
	public void registerSkuProblem() throws SQLException{
		if (!this.isRegistered) {
			DatabaseLayer dl = RepositoriesFactory.getInstance().getShopilaRepository();		
			dl.update("INSERT INTO SHOPILA_PRODUCTS_ERRORS VALUES ('"+this.skuUpc+"','"+this.cause+"',0,'"+this.date+"')");
			dl.commitTransaction();
			dl.close();	
			System.out.println(this.skuUpc+" Registered!");
		} else System.out.println(this.skuUpc+" already registered!");
	}
	
	public boolean isAlreadyRegistered(){
		return this.isRegistered;
	}
	
	public static void main(String[] args) {
		SkuProblem sp = new SkuProblem("200-AIRWARE","Item Discontinued","20061110");
		System.out.println(sp.getSkuUpcNumber());
		System.out.println(sp.isAlreadyRegistered());
		System.out.println(sp.getReason());
		System.out.println(sp.getDateAdded());
		try {
			sp.registerSkuProblem();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
