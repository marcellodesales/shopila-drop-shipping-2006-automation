package com.shopila.ebusiness.model.marketplaceautomation.images;

import com.shopila.ebusiness.controller.automation.SuppliersImageToShopilaController;
import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.DirectoryFileLoader;
import com.shopila.global.filemanager.FileManagerController;
import com.shopila.global.filemanager.image.ImageWriter;

import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Hashtable;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Vector;

/*
 * @(#)SuppliersImagesManager
 * (c) COPYRIGHT 2006 SHOPILA INC.
 * SHOPILA CONFIDENTIAL PROPRIETARY
 * Template ID: ZBR05-STD-04-1940    Version: 01.00
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * shoms01   1:10:21 PM, 2005   LIBff35168   Initial creation.
 * shoms02	 9:44:33 PM, 2006
 */
public class SuppliersImagesManager {
		
	/**
	 * @uml.property  name="petraProdsInventory"
	 * @uml.associationEnd  qualifier="key:java.lang.Object java.util.Hashtable"
	 */
	private static Map<String, Hashtable> petraProdsInventory = null;
	
	protected static final String IMAGES_DIR = "K:\\suppliers data\\dbl\\images\\medium2\\medium\\";
	protected static final String IMAGES_CENTER_DIR = "K:\\suppliers data\\centralized-images\\";
	protected static final String IMAGES_CENTER_DIR_MANUFACTURERS = IMAGES_CENTER_DIR + "manufacturers\\";
	protected static final String IMAGES_CENTER_DIR_SUPPLIERS = IMAGES_CENTER_DIR + "suppliers\\"; 
	protected static final String IMAGES_CENTER_SELECTED_DIR = "K:\\suppliers data\\centralized-images\\selected\\";
	
	protected static final String YAHOO_PRODUCT_INVENTORY = "inventory2.csv";
	
	protected static final FileManagerController fileManager = FileManagerController.getInstance();
	protected static final SuppliersImageToShopilaController sitsc = SuppliersImageToShopilaController.getInstance();
	
	public enum SupplierImageEnum {								
		ROTHMAN("100","rothman"),
		TBALL("200","tball"),
		PETRA("300","petra"),
		DBL("400","dbl"),
		TECHDATA("500","techdata"),
		DANDH("600","dandh");
		
		private final String code;
		private final String supplierName;
		private final String imgRepositoryFrom;
		private final String imgRepositoryTo;
		SupplierImageEnum(String code, String supplierName){
			this.code = code;  
			this.supplierName = supplierName;
			this.imgRepositoryFrom = IMAGES_CENTER_DIR_SUPPLIERS + supplierName + "\\"; 
			this.imgRepositoryTo = IMAGES_CENTER_SELECTED_DIR + supplierName + "\\" + "yahoo\\";
		}		
		
		/**
		 * @return  Returns the code.
		 * @uml.property  name="code"
		 */
		public String getCode(){ return this.code; }
		
		public String getImageRepositoryFrom(){ return this.imgRepositoryFrom; }
		public String getImageRepositoryTo(){ return this.imgRepositoryTo; }
		public String getImageFullPathFrom(String imageName){ return this.imgRepositoryFrom + ""+imageName; }
		public String getImageFullPathTo(String imageName){ return this.imgRepositoryTo + ""+imageName; }
		public String getStoredProcedureString() { return "SP_SUPPLIER_IMAGES_"+this.supplierName.toUpperCase(); }
		public String getStoredProcedureUpdateString() { return "INSERT INTO SHOPILA_SUPPLIERS_DATA_IMAGES_"+this.supplierName.toUpperCase()+" VALUES (?,?)"; }
		/**
		 * @return  Returns the supplierName.
		 * @uml.property  name="supplierName"
		 */
		public String getSupplierName() { return this.supplierName; }
		
		public static SupplierImageEnum getSupplierImageEnum(String code){
			if (code.equals("100")){
				return ROTHMAN;
			} else
			if (code.equals("200")){
				return TBALL;
			} else 

			if (code.equals("300")){
				return PETRA;
			} else 
			if (code.equals("400")){
				return DBL;
			} else 
			if (code.equals("500")){
				return TECHDATA;
			} else	return DANDH;				
		}
	};

    
	/**
	 * @param args
	 * @throws SQLException
	 * @throws ClassNotFoundException
	 * @throws IOException 
	 */
	public static void main(String[] args) throws SQLException, ClassNotFoundException, IOException {
		
		//SuppliersImageDownloader.getInstance().downloadAllSuppliersImages();
		
		//move images from directories like petra CD
		//SuppliersImagesCentralizer.getInstance().centralizeAllImagesFromSuppliers();
		
		//SuppliersImagesToMarketPlaces.getInstance().updateImagesListShopilaDB();
		
		SuppliersImagesToMarketPlaces.getInstance().finalizeImagesForUploadYahoo();
		//SuppliersImagesToMarketPlaces.getInstance().finalizeFromCSVUpload();
		//SuppliersImagesToMarketPlaces.getInstance().fixWebsiteImages();

		//SuppliersImagesToMarketPlaces.getInstance().generateSQLImagesForSupplier(SupplierImageEnum.TBALL,".JPG");
		
	}
}
