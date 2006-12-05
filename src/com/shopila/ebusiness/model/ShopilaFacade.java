package com.shopila.ebusiness.model;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

import com.shopila.ebusiness.controller.automation.CustomerServicesFeedbackController;
import com.shopila.ebusiness.controller.automation.ShopilaToMarketplacesController;
import com.shopila.ebusiness.controller.automation.SuppliersToShopilaController;
import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles.ShopilaFeeds;
import com.shopila.global.MyTimer;

public final class ShopilaFacade {

	public static int numberPages = 38;
	
	private ShopilaFacade() {
	}
	
	/*
	 * @(#)ShopilaTasksManagerEnum
	 * (c) COPYRIGHT 2006 SHOPILA INC.
	 * SHOPILA CONFIDENTIAL PROPRIETARY
	 * Template ID: ZBR05-STD-04-1940    Version: 01.00
	 *
	 * REVISION HISTORY:
	 * Author    Date           CR Number    Brief Description
	 * -------   ------------   ----------   ----------------------------
	 * shoms01   6:26:57 PM, 2006   LIBff35168   Initial creation.
	 * 
	 */
	private enum ShopilaTasksManagerEnum {
		
		GENERATE_AMAZON_INVENTORY_COMPLETE_FOR_LOWESTPRICES,
		GENERATE_AMAZON_INVENTORY_SELECTED_PRODUCTS,		
		GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY,
		GENERATE_EBAY_INVENTORY_TURBOLISTER,
		GENERATE_GOOGLE_ADWORDS_INVENTORY_KEYWORDS,
		GENERATE_GOOGLE_BASE_MERGED_INVENTORY,
		GENERATE_SELLERCENTRAL_INVENTORY_COMPLETE,
		GENERATE_SELLERCENTRAL_INVENTORY_DELETE,
		GENERATE_SHOPILA_INVENTORY_UPDATES,
		GENERATE_SHOPILA_INVENTORY_NEW_PRODUCTS,
		GENERATE_SHOPILA_AMAZON_LOWEST_PRICES_WEBSITE,		
		GENERATE_YAHOO_MERGED_INVENTORY,
		
		/**
		 * Updates the shopila repository with the data of the.
		 * Amazon lowest prices website. It requires first to 
		 * save all the webpages that list the lowest prices
		 * and save on the local webserver described on the place.
		 */	
		UPDATE_SHOPILA_DATABASE_CRAWL_LOWESTPRICES,
		
		/**
		 * Updates the repository for each of the suppliers.
		 * The repositories are listed on the XML descriptors 
		 * on the configuration directory. Each repository is
		 * set up as an ODBC connection on the running machine.
		 */
		UPDATE_SHOPILA_DATABASE_SETUP_SUPPLIERS,
		
		/**
		 * Updates the repository with the feedback from 
		 * customer services with the list of sku errors. 
		 */		
		UPDATE_SHOPILA_SKU_ERROR_LIST_FROM_CUSTOMERSERVICES;
		
		public void execute() throws Exception {
			
			switch (this) {
			case GENERATE_AMAZON_INVENTORY_COMPLETE_FOR_LOWESTPRICES:
				ShopilaToMarketplacesController.getInstance().generateAmazonFeed(true);
				System.out.println("Feeder saved at "+ShopilaFeeds.AMAZON);
				GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY.execute();
				break;			
			case GENERATE_AMAZON_INVENTORY_SELECTED_PRODUCTS:
				ShopilaToMarketplacesController.getInstance().generateAmazonFeed(false);
				System.out.println("Feeder saved at "+ShopilaFeeds.AMAZON);
				GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY.execute();
				break;
			case GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY:
				ShopilaToMarketplacesController.getInstance().generateInventoryReports();
				System.out.println("Feeder saved at "+ShopilaFeeds.INVENTORY);
				break;
			case GENERATE_EBAY_INVENTORY_TURBOLISTER:
				ShopilaToMarketplacesController.getInstance().generateEbayFeed();
		    	System.out.println("Feeder saved at "+ShopilaFeeds.EBAY);
				break;
			case GENERATE_GOOGLE_ADWORDS_INVENTORY_KEYWORDS:
				ShopilaToMarketplacesController.getInstance().generateGoogleAdwords();
				System.out.println("Feeder saved at "+ShopilaFeeds.GOOGLEADWORDS);
				break;
			case GENERATE_GOOGLE_BASE_MERGED_INVENTORY:
				ShopilaToMarketplacesController.getInstance().generateMergedFiles(ShopilaFeeds.GOOGLEBASE,"shopila_google_base.txt",".txt");
				System.out.println("Feeder saved at "+ShopilaFeeds.GOOGLEBASE);
				break;				
			case GENERATE_SELLERCENTRAL_INVENTORY_COMPLETE:
				ShopilaToMarketplacesController.getInstance().generateAmazonSellerCetralFeed();
				System.out.println("Feeder saved at "+ShopilaFeeds.SELLERCENTRAL);
				break;
			case GENERATE_SELLERCENTRAL_INVENTORY_DELETE:
				ShopilaToMarketplacesController.getInstance().generateDeleteAmazonSellerCentralFeed();
				System.out.println("Feeder saved at "+ShopilaFeeds.SELLERCENTRAL);
				break;
			case GENERATE_SHOPILA_AMAZON_LOWEST_PRICES_WEBSITE:
				ShopilaToMarketplacesController.getInstance().generateShopilaAmazonLowestPricesWebsiteFeeds();
				System.out.println("Feeder saved at "+ShopilaFeeds.SHOPILA);
				break;
			case GENERATE_SHOPILA_INVENTORY_UPDATES:
				ShopilaToMarketplacesController.getInstance().generateShopilaComInventoryFeed();
				System.out.println("Feeder saved at "+ShopilaFeeds.SHOPILA);
				break;							
			case GENERATE_SHOPILA_INVENTORY_NEW_PRODUCTS:
				ShopilaToMarketplacesController.getInstance().generateShopilaComNewFeeds();
				System.out.println("Feeder saved at "+ShopilaFeeds.SHOPILA);
				break;
			case GENERATE_YAHOO_MERGED_INVENTORY:
				ShopilaToMarketplacesController.getInstance().generateMergedFiles(ShopilaFeeds.YAHOO,"data.txt",".txt");
				System.out.println("Feeder saved at "+ShopilaFeeds.YAHOO);
				break;				
			case UPDATE_SHOPILA_DATABASE_CRAWL_LOWESTPRICES:			
		    	SuppliersToShopilaController.getInstance().updateAmazonLowestPrices(numberPages);
		    	System.out.println("Lowest Prices crawled");
				break;
			case UPDATE_SHOPILA_DATABASE_SETUP_SUPPLIERS:				
				SuppliersToShopilaController.getInstance().setUpShopilaDatabaseForTransfer();
				SuppliersToShopilaController.getInstance().setUpSuppliersFilesForTransfer();
				//SuppliersToShopilaController.getInstance().updateSuppliersRepositoriesData();
				System.out.println("The database was set up and the supplier files were fixed...");
				break;
			case UPDATE_SHOPILA_SKU_ERROR_LIST_FROM_CUSTOMERSERVICES:			
		    	CustomerServicesFeedbackController.loadAndUpdateSkuProblems();
		    	System.out.println("The Error list was checked from "+ShopilaFeeds.CUSTOMERSERVICES);
				break;										
			}
		}		
	}
		
	/**
	 * @param args
	 * @throws IOException 
	 * @throws UnsupportedEncodingException 
	 * @throws InterruptedException 
	 */
	public static void main(String[] args) throws Exception  {		
		 
		MyTimer time = new MyTimer();
		//ShopilaToMarketplacesController.getInstance().generateMergedFiles(ShopilaFeeds.PRICEGRABBER,"pricegrabber.txt",".txt");
		
		//Update the list of the SKU errors from customer services
		//ShopilaTasksManagerEnum.UPDATE_SHOPILA_SKU_ERROR_LIST_FROM_CUSTOMERSERVICES.execute();
		
		//Generate the inventory information
		//ShopilaTasksManagerEnum.GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY.execute();		
		
        //###################################################################################
		//Upload the lowest prices from Amazon to the database ----------------------------- 
		ShopilaFacade.numberPages = 31;
		//ShopilaTasksManagerEnum.UPDATE_SHOPILA_DATABASE_CRAWL_LOWESTPRICES.execute();
		//System.out.println("Lowest Prices Download Finished... Transfer to Shopila Database");
////        //###################################################################################
        
        //###################################################################################
		//Setup the database state and fix supplier files --------------------------------
		//ShopilaTasksManagerEnum.UPDATE_SHOPILA_DATABASE_SETUP_SUPPLIERS.execute();   
		//ShopilaTasksManagerEnum.GENERATE_GOOGLE_BASE_MERGED_INVENTORY.execute();
        //SuppliersToShopilaController.getInstance().updateTitlesCategories();
        //###################################################################################
		
        //###################################################################################
        //Generates upload files for Market Places -------------------------------------------		
		//ShopilaTasksManagerEnum.GENERATE_AMAZON_INVENTORY_COMPLETE_FOR_LOWESTPRICES.execute();
		ShopilaTasksManagerEnum.GENERATE_AMAZON_INVENTORY_SELECTED_PRODUCTS.execute();
		//ShopilaTasksManagerEnum.GENERATE_SELLERCENTRAL_INVENTORY_COMPLETE.execute();
		//ShopilaTasksManagerEnum.GENERATE_SELLERCENTRAL_INVENTORY_DELETE.execute();
		//ShopilaTasksManagerEnum.GENERATE_CUSTOMER_SERVICES_CURRENT_SHOPILA_INVENTORY.execute();
		//ShopilaTasksManagerEnum.GENERATE_SHOPILA_INVENTORY_UPDATES.execute();
		
        //###################################################################################
        
//		Thread task = new Thread("GenerateFeeder"){
//			
//			public void run(){
//		        //Generates Feeders--------------------------------------------------------------
//		        try {
//					ShopilaFacade.getInstance().generateFeederFiles();
//				} catch (UnsupportedEncodingException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				} catch (IOException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//		        //-------------------------------------------------------------------------------				
//			}
//		};
//		task.start();
//		System.out.println("waiting to build the file");
//		//task.join();
//		System.out.println("Now let's build the zip file");		
//		//ZipFilesManager.createZipFile(new String[]{ShopilaFeeds.GOOGLEBASE+"shopila_google_base.txt"},ShopilaFeeds.GOOGLEBASE+"shopila_google_base.zip","sub");
//		System.out.println("Zip file written for googlebase");

//		URL url = new URL("ftp://shopilacom:shopila507@ftp.productsubmit.adcentral.yahoo.com/1041304/");
//		URLConnection urlc = url.openConnection();
//		InputStream is = urlc.getInputStream(); // To download
//		OutputStream os = urlc.getOutputStream(); // To upload
				
//        int[] x = new int [] {2,3,4};
//        int y[] = new int [] {2,3,4};
//        int z[][] = new int [][] {x,y};
//        int zz[][] = new int [2][100];        
//
//        System.out.println("300-2233".substring(4,8));
//        System.out.println("300-2233".substring(4,4));
//       	for (ShopilaFeeds s : ShopilaFeeds.values()){
//    		System.out.println(s);
//    	}
        long elapsed = time.getElapsedTime();
        System.out.println("###### Finished to run the facade...");
    	System.out.print("THE WHOLE PROCESS TOOK "+elapsed+" ms");
    	System.out.print(" or "+elapsed/1000+ " s");
    	System.out.println(" or "+(elapsed/1000)/60+ " m");    	
	}
}
