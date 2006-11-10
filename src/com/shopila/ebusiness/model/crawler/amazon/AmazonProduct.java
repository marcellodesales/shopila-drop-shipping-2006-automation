package com.shopila.ebusiness.model.crawler.amazon;

public class AmazonProduct {

	private String SKU;
	private String ASIN;
	private String title;
	private String amazonCategory;
	private float price;
	private float lowestPrice;
	
	protected AmazonProduct(String sku, String asin, String title, float price, float lowestPrice){
		this.SKU         = sku;
		this.ASIN        = asin;
		this.title       = title.trim();
		this.price       = price;
		this.lowestPrice = lowestPrice;
		//this.setTitleAndCategory();
	}
	
	/**
	 * Returns a sku for the database from the Shopila Sku
	 * @param shopilaSku CCC-SKU_FROM_MANUFACTURER
	 * @return SKU_FROM_MANUFACTURER in only digits
	 */
	public static String getSkuFixed(String shopilaSku){
		return shopilaSku.substring(3).toUpperCase().replace(" ","").replace("-","").replace(".","").
		replace("+","").replace("/","").replace("=","").replace("*","").
		replace(")","").replace("(","").replace("SEI","").replace("++","").
		replace("#","").replace("@","");
	}
	
	public String getSkuFix(){
		return getSkuFixed(this.SKU);
	}
	
	public boolean isTheLowestPrice(){
		return this.price == this.lowestPrice;
	}

	/**
	 * @return  Returns the aSIN.
	 * @uml.property  name="aSIN"
	 */
	public String getASIN() {
		return this.ASIN;
	}

	/**
	 * @return  Returns the lowestPrice.
	 * @uml.property  name="lowestPrice"
	 */
	public float getLowestPrice() {
		return this.lowestPrice;
	}

	/**
	 * @return  Returns the price.
	 * @uml.property  name="price"
	 */
	public float getPrice() {
		return this.price;
	}

	/**
	 * @return  Returns the sKU.
	 * @uml.property  name="sKU"
	 */
	public String getSKU() {
		return this.SKU;
	}	
	
	public void printAll(){
		System.out.println("SKU: "+this.SKU);
		System.out.println("ASIN: "+this.ASIN);
		System.out.println("Title: "+this.title);
		System.out.println("Category: "+this.getAmazonCategory());
		System.out.println("Price: "+this.price);
		System.out.println("LowestPrice: "+this.lowestPrice);
		System.out.println("Is Shopila Lowest Price: "+this.isTheLowestPrice());
	}
	
	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public boolean equals(Object o){
		return o instanceof AmazonProduct &&
		((AmazonProduct)o).ASIN.equalsIgnoreCase(this.SKU);
	}

	/**
	 * @return  Returns the title.
	 * @uml.property  name="title"
	 */
	public String getTitle() {
		return this.title;
	}
	
	private void setTitleAndCategory(){
		final int indexCategory = this.title.indexOf('[');  
		if (indexCategory == -1)
			this.amazonCategory = "";
		else {	
			final int indexCategoryClosing = this.title.indexOf(']');
			if (indexCategoryClosing == -1)
				this.amazonCategory = this.title.substring(indexCategory+1);				
			else 
				this.amazonCategory = this.title.substring(indexCategory+1,this.title.length()-1);
			this.title = this.title.substring(0,indexCategory-1);
		}
	}
	
	/**
	 * @return  Returns the amazonCategory.
	 * @uml.property  name="amazonCategory"
	 */
	public String getAmazonCategory(){		
		if (this.amazonCategory == null){
			final int indexCategory = this.title.indexOf('[');  
			if (indexCategory == -1)
				this.amazonCategory = "";
			else {	
				final int indexCategoryClosing = this.title.indexOf(']');
				if (indexCategoryClosing == -1)
					this.amazonCategory = this.title.substring(indexCategory+1);
				else 
					this.amazonCategory = this.title.substring(indexCategory+1,this.title.length()-1);
				this.title = this.title.substring(0,indexCategory-1).trim();
			}
		}
		return this.amazonCategory;		
	}
	
	public static void main(String[] args) {
		
		AmazonProduct ap = new AmazonProduct("200-asa222323","232323","HUMAX T2500 Digital Video Recorder with TiVo [Electronics] ",2,2);
		AmazonProduct ap2 = new AmazonProduct("200-asa222323","232323","15-Inch LCD Television-model:LCD1504U ",2,2);
		AmazonProduct ap3 = new AmazonProduct("200-asa222323","232323","Write-once CD-r for Audio [Electronics ",2,2);
		
		System.out.println(ap3.getSkuFix());
		
		ap.printAll();
		System.out.println();
		ap2.printAll();
		System.out.println();
		ap3.printAll();
	}
}
