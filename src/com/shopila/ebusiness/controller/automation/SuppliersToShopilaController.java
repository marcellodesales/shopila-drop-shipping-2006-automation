package com.shopila.ebusiness.controller.automation;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

import com.shopila.ebusiness.bindings.suppliers.Suppliers;
import com.shopila.ebusiness.model.crawler.amazon.AmazonCrawler;
import com.shopila.ebusiness.model.crawler.amazon.AmazonCrawlerActuator;
import com.shopila.ebusiness.model.crawler.amazon.AmazonProduct;
import com.shopila.ebusiness.model.crawler.amazon.ExcelReportFactory;
import com.shopila.ebusiness.model.crawler.amazon.PageDownloadedPackageSynchronizer;
import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles.ShopilaFeeds;
import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.ebusiness.model.supplierautomation.SupplierToDatabase;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.status.DateCreationModifiedStrategy;
import com.shopila.global.filemanager.status.DateLastChangeModifiedStrategy;
import com.shopila.global.filemanager.status.FileCreatedStrategy;
import com.shopila.global.filemanager.status.FileDateModifiedObserverRunnable;
import com.shopila.global.filemanager.text.TextFileManager;

public class SuppliersToShopilaController {

	public int numberPages;
	
	private final String LOWEST_PRICES_TABLE = "SHOPILA_AMAZON_LOWEST_PRICES"; 
	private final String AMAZON_LOCAL_PAGES = "P:/amazon-lowest-prices/";
	private final String XLS_REPORT_TO_SAVE = "P:/amazon-lowest-prices/lowestParsed.xls";
	private final String XLS_AMAZON_TITLES_REPORT = "P:/amazon-lowest-prices/titlesParsed.xls";
	/**
	 * Singleton instance...
	 */
	private static SuppliersToShopilaController singleton;

	private SuppliersToShopilaController() {
	}

	/**
	 * Get's an instance of this singleton...
	 */
	public synchronized static SuppliersToShopilaController getInstance() {
		if (singleton == null) {
			singleton = new SuppliersToShopilaController();
		}
		return singleton;
	}
	
	private void saveLowestPricesinXSL(Collection<AmazonProduct> prods){
		try {
			ExcelReportFactory.getInstance().createExcelReport(prods,XLS_REPORT_TO_SAVE);		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void saveTitlesinXSL(Collection<AmazonProduct> prods){
		try {
			ExcelReportFactory.getInstance().createAmazonTitleExcelReport(prods,XLS_AMAZON_TITLES_REPORT);		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void updateTitlesCategories(){
		Collection<AmazonProduct> prods = new Vector<AmazonProduct>();
		AmazonCrawlerActuator crawler = null;		
		for (int i = 0; i < this.numberPages; i++) { 
			System.out.println("-> Shopila Crawlers at "+AMAZON_LOCAL_PAGES+(i+1)+".htm");
			crawler = new AmazonCrawlerActuator(AMAZON_LOCAL_PAGES+(i+1)+".htm");
			prods = AmazonCrawlerActuator.copyAll(crawler.parseAmazonLowestPriceProducts(), prods);
			System.out.println("Shopila's Amazon Web Crawler retrived "+prods.size()+" products...");
		}
		saveTitlesinXSL(prods);		
	}
	
	public void updateAmazonLowestPrices(final int numberPages) throws InterruptedException{
		
		this.numberPages = numberPages;
		
		Thread checkFile = new Thread(new FileDateModifiedObserverRunnable("P:\\amazon-lowest-prices\\ShopilaPage-"+numberPages+".html",new DateLastChangeModifiedStrategy()));
		checkFile.start();	
		checkFile.join();
	
		PageDownloadedPackageSynchronizer pdps = new PageDownloadedPackageSynchronizer(numberPages);
		for (int i = 0; i < numberPages; i++) {
			new Thread(new AmazonCrawler(pdps,i+1)).start();				
		}				
		Collection<AmazonProduct> prods = pdps.consumeLowestPricesCollection();		
		saveLowestPricesinXSL(prods);
		try {
			DatabaseLayer dl = RepositoriesFactory.getInstance().getShopilaRepository();
			dl.update("DELETE FROM \"SHOPILA_AMAZON_LOWEST_PRICES_YESTERDAY\"");
			//dl.storedProcedureWithoutResult("SP_AMAZON_SAVE_YESTERDAY_LOWEST_PRICES");
			dl.update("DELETE FROM \"" +LOWEST_PRICES_TABLE+ "\"");
			System.out.println("Update the lowest prices...");
			
			dl.setAutoCommit(false);
			dl.setPS("INSERT INTO \"" +LOWEST_PRICES_TABLE+ "\" VALUES (?,?,?,?,?,?,?)");
			
			for(AmazonProduct prod: prods){				
				dl.setStringValuePS(1,prod.getSKU());
				dl.setStringValuePS(2,prod.getSkuFix());
				dl.setStringValuePS(3,"");
				dl.setIntValuePS(4,0);
				dl.setStringValuePS(5,prod.getASIN());
				dl.setDoubleValuePS(6,prod.getPrice());
				dl.setDoubleValuePS(7,prod.getLowestPrice());
					
				dl.addBatchPS();
			}
			dl.executeBatch();
			System.out.println("Lowest Prices on Shopila Repository!");
			dl.commitTransaction();
			dl.close();			

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void updateAmazonSellerCentralInventoryInfo() throws InterruptedException{
						
		Thread checkFile = new Thread(new FileDateModifiedObserverRunnable(ShopilaFeeds.SELLERCENTRAL+"\\inventory.txt",new FileCreatedStrategy()));
		checkFile.start();	
		checkFile.join();
	
		try {
			DatabaseLayer dl = RepositoriesFactory.getInstance().getShopilaRepository();
			dl.update("DELETE FROM \"SHOPILA_MARKET_PLACES_PRODUCTS_SELLERCENTRAL\"");
			System.out.println("Update the Seller Central inventory table...");
			
			dl.setAutoCommit(false);
			dl.setPS("INSERT INTO \"SHOPILA_MARKET_PLACES_PRODUCTS_SELLERCENTRAL\" VALUES (?,?,?,?,?)");
			
			
			
			for(AmazonProduct prod: prods){				
				dl.setStringValuePS(1,prod.getSKU());
				dl.setStringValuePS(2,prod.getSkuFix());
				dl.setStringValuePS(3,"");
				dl.setIntValuePS(4,0);
				dl.setStringValuePS(5,prod.getASIN());
				dl.setDoubleValuePS(6,prod.getPrice());
				dl.setDoubleValuePS(7,prod.getLowestPrice());
					
				dl.addBatchPS();
			}
			dl.executeBatch();
			System.out.println("Lowest Prices on Shopila Repository!");
			dl.commitTransaction();
			dl.close();			

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}	
	
	public void updateSuppliersRepositoriesData(){		
		DatabaseLayer shopilaRepository = null;
		try {
			Suppliers suppliers = RepositoriesFactory.getInstance().getSupplierRepositories(); 
			shopilaRepository = RepositoriesFactory.getInstance().getShopilaRepository();
			final int numOfSuppliers = suppliers.getShopilaSupplierCount();
			
			shopilaRepository.setAutoCommit(false);
			for (int i = 0; i < numOfSuppliers; i++) {
				System.out.println();
				System.out.println("########### Starting for supplier "+suppliers.getShopilaSupplier(i).getName()+" ################");
				System.out.println("### Supplier File: "+suppliers.getShopilaSupplier(i).getRepository().getSrc());
				System.out.println("### SQL INSERT: "+suppliers.getShopilaSupplier(i).getBindings().getSqls().getInsert());
				System.out.println();
				SupplierToDatabase.fullCopyOptimized(suppliers.getShopilaSupplier(i),shopilaRepository);								
			}
			shopilaRepository.commitTransaction();
			shopilaRepository.close();

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}			
	}
	
	/**
	 * Fixes Petra file Header. 
	 */
	public void fixPetraDataFile(final String fileName){
	    
		TextFileManager tfm = TextFileManager.getInstance();
		try {
			
			List lines = tfm.getFileLines(fileName);
			
			if (lines.get(0).equals("All Products with Quantity on Hand")){				
				lines.remove(0); //removes and shifts the collection up
				lines.remove(0); //so remove the first line again
				tfm.saveFile(fileName,lines);
				System.out.println("Petra Data File was fixed!");
			} else
				System.out.println("Petra File was already fixed!");
			
	    } catch (IOException e) {
	    }
	}
	
	/**
	 * Fixes Petra file Header. 
	 */
	public void fixDandHDataFile(String fileName){
	    
		TextFileManager tfm = TextFileManager.getInstance();
		try {
			
			List<String> lines = tfm.getFileLines(fileName);
			
			StringTokenizer st = new StringTokenizer(((String)lines.get(0)),",");
			lines.remove(0);
			String firstline = "\"";
			while (st.hasMoreTokens()){
				firstline = firstline + st.nextToken()+"\",\"";
			}
			firstline = firstline.substring(0,firstline.length()-2);			
			lines.add(0,firstline);						
			
			tfm.saveFile(fileName,lines);
	
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }
	}
	
	/**
	 * Converts the files to the ones needed for the process.
	 * - Tab delimited into CSV (Comma Delimited)
	 * -  XLS to CSV
	 * 
	 * TODO: NEEED TO UPDATE THE XML DESCRIPTORS TO USE This feature..
	 * @throws IOException 
	 * @throws UnsupportedEncodingException 
	 */
	public void setUpSuppliersFilesForTransfer() throws UnsupportedEncodingException, IOException{
		System.out.println();
		
		final String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
		String supplierFileName = "P:\\supplier-access-data\\dandh\\supplier-dandh-"+date+".csv";		
//		try {
//			Thread checkFile = new Thread(new FileDateModifiedObserverRunnable(supplierFileName,new DateCreationModifiedStrategy()));
//			checkFile.start();	
//			checkFile.join();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		System.out.println("########### Setting up Suppliers File ################");
//		System.out.println("### Fixing Headers ");				
//		System.out.println("* D&H CSV file Validated: Header without the Double quotes (\") ");		
//		this.fixDandHDataFile(supplierFileName);		
//		System.out.println();

		supplierFileName = "P:\\supplier-access-data\\petra\\supplier-petra-"+date+".csv";
		System.out.println("* Petra CSV file Validated: Irregular header");
		try { 																					//Petra file are updates not on the day we download
			Thread checkFile2 = new Thread(new FileDateModifiedObserverRunnable(supplierFileName,new FileCreatedStrategy()));
			checkFile2.start();	
			checkFile2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}				
		this.fixPetraDataFile(supplierFileName);		
		System.out.println();
/*
		System.out.println("* DBL (Descriptions) TAB to CSV transformation...");
		String dblDir = "P:\\supplier-access-data\\dbl\\";
		FileManagerController.getInstance().convertTabToCSVDelimited(dblDir+"supplier-desc-dbl.txt",dblDir+"supplier-desc-automation-dbl.csv");
		System.out.println("DBL File Converted: Descriptions");
		System.out.println();
		
		System.out.println("* DBL (Inventory) TAB to CSV transformation...");
		FileManagerController.getInstance().convertTabToCSVDelimited(dblDir+"supplier-dbl.csv",dblDir+"supplier-inv-automation-dbl.csv");
		System.out.println("DBL File Converted: Inventory");
		System.out.println();

		System.out.println("* TBall TAB to CSV transformation...");
		String tballDir = "p:/supplier-access-data/tball/";
		FileManagerController.getInstance().convertXLStoCSVDelimited("p:/supplier-access-data/tball/supplier-tball.xls",tballDir+"supplier-automation-tball.csv");
		System.out.println("TBALL File Converted: Inventory");
		System.out.println();	
		
		System.out.println("* Rothman TAB to CSV transformation...");
		String rothmanDir = "P:\\supplier-access-data\\rothman\\";
		FileManagerController.getInstance().convertXLStoCSVDelimited(rothmanDir+"supplier-rothman.xls",rothmanDir+"supplier-automation-rothman.csv");
		System.out.println("ROTHMAN File Converted: Inventory");
		System.out.println();
	*/	
			
	}
	
	/**
	 * Clears the tables on the Shopila Database that holds the suppliers data before validation.
	 */
	public void setUpShopilaDatabaseForTransfer(){
		DatabaseLayer shopilaRepository = null;
		try {
			shopilaRepository = RepositoriesFactory.getInstance().getShopilaRepository();
			
			shopilaRepository.setAutoCommit(false);

			System.out.println("########### Setting up Shopila Database ################");
			System.out.println("### Cleaning the Tables");
			System.out.println("### SHOPILA_SUPPLIERS_DATA_INVENTORY_supplier");
			System.out.println("### SHOPILA_SUPPLIERS_DATA_PRODUCTS_supplier");
			System.out.println("### SKUFIXED_supplier");
			System.out.println();
			
			shopilaRepository.update("DELETE FROM SHOPILA_MARKET_PLACES_AMAZON_SELLERCENTRAL");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_INVENTORY_DBL");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_DANDH");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_DBL");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_PETRA");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_ROTHMAN");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_TBALL");
			shopilaRepository.update("DELETE FROM SHOPILA_SUPPLIERS_DATA_PRODUCTS_TECHDATA");			
			
			shopilaRepository.update("DELETE FROM SKUFIXED_DANDH");
			shopilaRepository.update("DELETE FROM SKUFIXED_DBL");
			shopilaRepository.update("DELETE FROM SKUFIXED_PETRA");
			shopilaRepository.update("DELETE FROM SKUFIXED_ROTHMAN");
			shopilaRepository.update("DELETE FROM SKUFIXED_TBALL");
			shopilaRepository.update("DELETE FROM SKUFIXED_TECHDATA");
											
			shopilaRepository.update("DELETE FROM TEMP_COSTS_CALCULATION");
			shopilaRepository.update("DELETE FROM TEMP_SHOPILA_FINAL_PRICES");
			
			shopilaRepository.commitTransaction();
			shopilaRepository.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}					
	}
	
	public void runSKUFixes() throws SQLException{
		/*/TODO: NEED TO MIGRATE ACCESS DUE TO LACK OF SUPPORT to stored procedures...
		 * DatabaseLayer shopilaRepository = RepositoriesFactory.getInstance().getShopilaRepository();
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		shopilaRepository.storedProcedureNullResult("SP_PROCESS_SETUP_SELECTION_SKUFIX_DANDH_INVENTORY");
		*/
	}
}
