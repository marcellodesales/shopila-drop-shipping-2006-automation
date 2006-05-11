/*
 * @(#)Product.java
 *
 * (c) COPYRIGHT 2005 SHOPILA CORP.
 * SHOPILA CONFIDENTIAL PROPRIETARY
 * Template ID: ZUS05-STD-04-1940    Version: 00.01
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * shmj001   Aug 31, 2005   LIBff35168   Initial creation.
 */
package com.shopila.ebusiness.model;

public class Product {

        /** OID is used to identify the entity. */
	private String OID;
	/** UPC is the Universal Product Code used to identify a product. */
	private String UPC;
	/** SKU is the marchant code used to identify a product on a store. */
	private String SKU;
	/** Title is the title used on the product. */
	private String title;
	/** Description is the description of the product. */
	private String description;
	private String htmlDescription;
	private String img;
	private String weight;

	protected Product(String OID){
		this.OID = OID;
		System.out.println("Creating a product with ID ="+this.OID);
	}

	/**
	 * @return  Returns the description.
	 * @uml.property  name="description"
	 */
	public String getDescription() {
		return description;
	}
	/**
	 * @param description  The description to set.
	 * @uml.property  name="description"
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/**
	 * @return  Returns the htmlDescription.
	 * @uml.property  name="htmlDescription"
	 */
	public String getHtmlDescription() {
		return htmlDescription;
	}
	/**
	 * @param htmlDescription  The htmlDescription to set.
	 * @uml.property  name="htmlDescription"
	 */
	public void setHtmlDescription(String htmlDescription) {
		this.htmlDescription = htmlDescription;
	}
	/**
	 * @return  Returns the img.
	 * @uml.property  name="img"
	 */
	public String getImg() {
		return img;
	}
	/**
	 * @param img  The img to set.
	 * @uml.property  name="img"
	 */
	public void setImg(String img) {
		this.img = img;
	}
	/**
	 * @return  Returns the sKU.
	 * @uml.property  name="sKU"
	 */
	public String getSKU() {
		return SKU;
	}
	/**
	 * @param sKU  The sKU to set.
	 * @uml.property  name="sKU"
	 */
	public void setSKU(String sku) {
		SKU = sku;
	}
	/**
	 * @return  Returns the title.
	 * @uml.property  name="title"
	 */
	public String getTitle() {
		return title;
	}
	/**
	 * @param title  The title to set.
	 * @uml.property  name="title"
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * @return  Returns the uPC.
	 * @uml.property  name="uPC"
	 */
	public String getUPC() {
		return UPC;
	}
	/**
	 * @param uPC  The uPC to set.
	 * @uml.property  name="uPC"
	 */
	public void setUPC(String upc) {
		UPC = upc;
	}
	/**
	 * @return  Returns the weight.
	 * @uml.property  name="weight"
	 */
	public String getWeight() {
		return weight;
	}
	/**
	 * @param weight  The weight to set.
	 * @uml.property  name="weight"
	 */
	public void setWeight(String weight) {
		this.weight = weight;
	}
}
