package com.shopila.ebusiness.model.marketplaceautomation;

import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.FileManagerController;
import com.shopila.global.filemanager.text.TextFileManager;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

public final class GenerateUploadFiles {
	
	public static enum ShopilaFeeds {
		
		AMAZON("amazon"),		
		EBAY("ebay"),
		GOOGLEADWORDS("adwords"),
		GOOGLEBASE("googlebase"),
		INVENTORY("inventory"),
		CUSTOMERSERVICES("customerservices"),
		SELLERCENTRAL("sellercentral"),
		PRICEGRABBER("pricegrabber_new"),
		SHOPILA("shopila"),
		YAHOO("yahoo");
		
		private String marketPlaceNamefilePath;
		private static GenerateUploadFiles generateFile;
		private ShopilaFeeds(String filePath){
			this.marketPlaceNamefilePath = filePath;
			this.generateFile = GenerateUploadFiles.getInstance();
		}
				
		public void setupDirectories(){
			StringTokenizer st = new StringTokenizer(this.toString(),"/");
			String dir = "";
			while (st.hasMoreTokens()){
				dir = dir + st.nextToken() + "/";
				if (!(new File(dir).isDirectory()))
					FileManagerController.getInstance().createDirectory(dir);
			}			
		}
		
		public String toString(){
			String result = "";
			switch (this) {
			case SHOPILA:
			case GOOGLEBASE:
			case YAHOO:
			case SELLERCENTRAL:
			case PRICEGRABBER:
				result = "P:/uploaded-files/"+(new SimpleDateFormat("yyyy/yyyy-MM/")).format(new Date())+this.marketPlaceNamefilePath+"/"+(new SimpleDateFormat("dd")).format(new Date())+"/";
				break;
			case INVENTORY:				
				result = "P:/customerservices-bridge/"+(new SimpleDateFormat("yyyy/yyyy-MM/")).format(new Date())+(new SimpleDateFormat("dd")).format(new Date())+"/";
				break;
			case CUSTOMERSERVICES:
				result = "P:/customerservices-bridge/"+(new SimpleDateFormat("yyyy/yyyy-MM/")).format(new Date())+"/";
				break;
			default:
				result = "P:/uploaded-files/"+(new SimpleDateFormat("yyyy/yyyy-MM/")).format(new Date())+this.marketPlaceNamefilePath+"/"+(new SimpleDateFormat("dd")).format(new Date())+"/";;
			}				
			return result;
		}	
	}
	
	private static final GenerateUploadFiles singleton = new GenerateUploadFiles();
	
	private static final String FILE_DATE_FORMAT = "yyyyMMdd";
	
	public static GenerateUploadFiles getInstance(){
		return singleton;
	}
	
	private GenerateUploadFiles(){
		
	}
	
	/**
	 * Generates the Amazon file to be uploaded.
	 * @param marketPlaceNamefilePath
	 * @throws SQLException
	 */
	public void generateAmazonFile(boolean completeForLowestPrices) throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();
		//shopilaDL.storedProcedureWithoutResult("SP_PROCESS_RUN_STEP4_PRODUCTS_VALUES_CALCULATION");
		
		ResultSet amazonRS = (completeForLowestPrices) ? shopilaDL.storedProcedure("SP_PROCESS_RUN_STEP6_UPLOADS_AMAZON_FOR_LOWEST_PRICES") : shopilaDL.storedProcedure("SP_PROCESS_RUN_STEP6_UPLOADS_AMAZON_SELECTED_PRODUCTS"); 		
		final String TAB = "\t";
		final String item_is_market = "y", product_id_type = "3", item_condition = "11"; 
		String item_note = "We use the Amazon shopping cart exclusively! Brand new, with 100% satisfaction guarantee! Return within 30 days and get your money back. UPS shipping! No HI, AK, POB"; 
		final String expedited_shipping = "n", will_ship_internationally = "1";			  		
		List<String> lines = new Vector<String>();
		lines.add("item-is-marketplace"+TAB+"product-id"+TAB+"product-id-type"+TAB+"item-condition"+TAB+"item-note"+TAB+"price"+TAB+"sku"+TAB+"item-name"+TAB+"item-description"+TAB+"category1"+TAB+"image-url"+TAB+"quantity"+TAB+"add-delete"+TAB+"expedited-shipping"+TAB+"will-ship-internationally"+TAB+"shipping-fee"+TAB+"browse-path"+TAB+"storefront-feature"+TAB+"boldface"+TAB+"asin1"+TAB+"asin2"+TAB+"asin3");
		
		StringBuffer b = new StringBuffer();
		while (amazonRS.next()) {
			b.append(item_is_market+TAB);
			b.append(amazonRS.getString("product-id")+TAB);
			b.append(product_id_type+TAB);
			b.append(item_condition+TAB);
			b.append(item_note+TAB);
			b.append(amazonRS.getString("price")+TAB);
			b.append(amazonRS.getString("sku").replace(" ","")+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(amazonRS.getString("quantity")+TAB);
			b.append(""+TAB);
			b.append(expedited_shipping+TAB);
			b.append(will_ship_internationally+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			lines.add(b.toString());
			b.setLength(0);
		}
		
		try {
			String fileName = completeForLowestPrices ? "amazon_upload_automated_list_for_lowestprices" : "amazon_upload_automated_list_upto";
			this.saveSupplierFile(ShopilaFeeds.AMAZON,fileName,"txt",lines);
		} catch (UnsupportedEncodingException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} catch (IOException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}			
		shopilaDL.close();		
	}
	
	public void generateAmazonSellerCentralFile() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		
		ResultSet amazonRS = shopilaDL.storedProcedure("SP_PROCESS_RUN_STEP6_UPLOADS_AMAZON_SELLER_CENTRAL_PRODUCTS");
		final String TAB = "\t";
		final String product_id_type = "UPC";			  		
		final String condition = "New";
		List<String> lines = new Vector<String>();
		lines.add("TemplateType=ConsumerElectronics	Version=1.01	This row for Amazon.com use only.  Do not modify or delete.");
		//lines.add("product-id-type"+TAB+"standard-product-id"+TAB+"sku"+TAB+"item-price"+TAB+"quantity"+TAB+"item-condition"+TAB+"condition-note");
		lines.add("product-id-type"+TAB+"standard-product-id"+TAB+"sku"+TAB+"item-price"+TAB+"quantity");
		StringBuffer b = new StringBuffer();
		while (amazonRS.next()) {			
			b.append(product_id_type+TAB);						
			b.append(amazonRS.getString("standard-product-id")+TAB);			
			b.append(amazonRS.getString("sku").replace(" ","")+TAB);
			b.append(amazonRS.getString("item-price")+TAB);
			b.append(amazonRS.getString("quantity"));	
			//b.append(condition+TAB);
			//b.append(amazonRS.getString("condition-note"));
			lines.add(b.toString());
			b.setLength(0);
		}
		
		try {
			this.saveSupplierFile(ShopilaFeeds.SELLERCENTRAL,"amazon_sellercentral_upload_automated_list","txt",lines);
		} catch (UnsupportedEncodingException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} catch (IOException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}			
		shopilaDL.close();		
	}	
	
	/**
	 * @throws SQLException
	 */
	public void generateAmazonSellerCentralDeleteFile() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		
		ResultSet amazonRS = shopilaDL.storedProcedure("SP_PROCESS_RUN_STEP6_UPLOADS_AMAZON_SELLERCENTRAL_PRODUCTS_DEL");
		final String TAB = "\t";
		final String product_id_type = "UPC";			  		
		List<String> lines = new Vector<String>();
		lines.add("TemplateType=ConsumerElectronics	Version=1.01	This row for Amazon.com use only.  Do not modify or delete.");
		lines.add("product-id-type"+TAB+"standard-product-id"+TAB+"sku"+TAB+"item-price"+TAB+"quantity"+TAB+"update-delete");
		StringBuffer b = new StringBuffer();
		while (amazonRS.next()) {			
			b.append(product_id_type+TAB);								
			b.append(amazonRS.getString("standard-product-id")+TAB);			
			b.append(amazonRS.getString("sku").replace(" ","")+TAB);
			b.append(""+TAB);
			b.append(""+TAB);
			b.append("delete");
			lines.add(b.toString());
			b.setLength(0);
		}
		
		try {
			this.saveSupplierFile(ShopilaFeeds.SELLERCENTRAL,"amazon_sellercentral_delete_upload_automated_list","txt",lines);
		} catch (UnsupportedEncodingException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} catch (IOException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}			
		shopilaDL.close();		
	}
	
	/**
	 * Generates the lowest prices information to the website
	 * @throws SQLException
	 */
	public void generateShopilaAmazonLowestPrices() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		
		ResultSet amazonRS = shopilaDL.storedProcedure("SP_PROCESS_RUN_STEP6_UPLOADS_SHOPILA_AMAZON_LOWEST");	  		
		List<String> lines = new Vector<String>();		
		while (amazonRS.next()) {										
			lines.add("INSERT INTO amazon_lowest_prices VALUES ("+amazonRS.getString("products_id")+","+amazonRS.getString("price")+","+amazonRS.getString("quantity")+",NOW( ));");
		}
		
		try {
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"shopila_amazon_lowest_prices_website","txt",lines);
		} catch (UnsupportedEncodingException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} catch (IOException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}			
		shopilaDL.close();		
	}
	
	/**
	 * Generates a read-only file with the costs and suppliers values.
	 * @throws SQLException
	 */
	public void generateShopilaProductsCostsReport() throws SQLException{
		
		final String fileName = generateFileNameWithTimeStamp(ShopilaFeeds.INVENTORY,"latest_prices_uploaded","csv");
		if (!new File(fileName).exists()){ //generates a read-only file
			DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();
			ResultSet amazonRS = shopilaDL.storedProcedure("SHOPILA_CUSTOMERSERVICES_REPORT_INVENTORY_UPLOADED_SUPPLIERS");
			final String TAB = ",";			  		
			List<String> lines = new Vector<String>();
			List<String> cols = new LinkedList<String>();
			
			lines.add("SKU_SHOPILA_SUPPLIER: SKU used by the supplier");
			lines.add("SKU_MANUFACTURER: SKU used by the markeet places such as Google Amazon");
			lines.add("");
			
			cols.add("PRODUCT_ID");
			cols.add("SKU_SHOPILA_SUPPLIER");
			cols.add("SUPPLIER_SELECTED");
			cols.add("SKU_MANUFACTURER");			
			cols.add("UPC");			
			cols.add("LOWEST_COST");
			cols.add("AVAILABLE");
			cols.add("HEADLINE");
			cols.add("COST_ON_DBL");
			cols.add("COST_ON_DANDH");
			cols.add("COST_ON_PETRA");		
			cols.add("COST_ON_ROTHMAN");
			cols.add("COST_ON_TBALL");
			cols.add("COST_ON_TECHDATA");
			
			//get the database schema from the structure of the results
			StringBuilder line = new StringBuilder();
			for (String col : cols) {
				line.append(col+TAB);
			}
			lines.add(line.toString().substring(0,line.length()-1));
			line.setLength(0); //clears the buffer on the Builder
			
			String value = "";
			while (amazonRS.next()) {
				for (String col : cols) {
					value = amazonRS.getString(col);
					value = (value == null) ? "" : value;
					line.append(value + TAB); 
				}
				lines.add(line.toString().substring(0,line.length()-1));
				line.setLength(0); //clears the buffer on the Builder
			}		
			
			try {
				this.saveSupplierFile(ShopilaFeeds.INVENTORY,"latest_prices_uploaded","csv",lines);			
				FileManagerController.getInstance().setFileReadableOnly(fileName);
				
			} catch (UnsupportedEncodingException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			} catch (IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}			
			shopilaDL.close();
		}
	}	

	/**
	 * Generates the files for Shopila.com in format of SQLs to be processed on the MySQL 
	 * database of osCommerce instance on the server.
	 * @param marketPlaceNamefilePath
	 * @throws SQLException
	 */
	public void generateShopilaInventoryFiles() throws SQLException{

		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet shopilaWebRS = shopilaDL.select("SELECT INVENTORY, SPECIALS FROM SHOPILA_MARKET_PLACES_UPLOADS_SHOPILA_INV");
 		  		
		List<String> linesInventory = new Vector<String>();
		List<String> linesSpecials = new Vector<String>();		
		
		String special = "";
		while (shopilaWebRS.next()) {	

			linesInventory.add(shopilaWebRS.getString("INVENTORY"));
			special = shopilaWebRS.getString("SPECIALS");
			
			if (special != null)
				linesSpecials.add(special);
		}

		try {
			
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"products_online","sql",linesInventory);
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"products_specials_online","sql",linesSpecials);
			
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		shopilaDL.close();
	}
	
	/**
	 * Generates the files for Shopila.com in format of SQLs to be processed on the MySQL 
	 * database of osCommerce instance on the server.
	 * @param marketPlaceNamefilePath
	 * @throws SQLException
	 */
	public void generateShopilaNewAdditionsFiles() throws SQLException{

		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet shopilaWebRS = shopilaDL.select("SELECT PRODUCT_TABLE, PRODUCT_DESCRIPTIONS, PRODUCT_CATEGORIES, PRODUCT_SPECIALS FROM SHOPILA_MARKET_PLACES_UPLOADS_SHOPILA_PORTAL");
 		  		
		List<String> linesProducts = new Vector<String>(),
		linesDescriptions = new Vector<String>(),
		linesCategories = new Vector<String>(),
		linesSpecials = new Vector<String>();		
		
		String special = "";
		while (shopilaWebRS.next()) {				
			linesProducts.add(shopilaWebRS.getString("PRODUCT_TABLE"));
			linesDescriptions.add(shopilaWebRS.getString("PRODUCT_DESCRIPTIONS"));
			linesCategories.add(shopilaWebRS.getString("PRODUCT_CATEGORIES"));
			special = shopilaWebRS.getString("PRODUCT_SPECIALS");
			
			if (special != null)
				linesSpecials.add(special);
		}

		try {
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"new_products_online","sql",linesProducts);
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"new_products_descriptions","sql",linesDescriptions);
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"new_products_categories","sql",linesCategories);
			this.saveSupplierFile(ShopilaFeeds.SHOPILA,"new_products_specials_online","sql",linesSpecials);
			
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		shopilaDL.close();
	}
	
	public void generateGoogleAdwords() throws SQLException{

		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet shopilaWebRS = shopilaDL.storedProcedure("SP_SHOPILANET_UPLOADS_GOOGLE_ADWORDS");
 		  		
		List<String> linesWords = new Vector<String>(shopilaWebRS.getFetchSize()),
		linesWordsWithManufacs = new Vector<String>(shopilaWebRS.getFetchSize());
		linesWords.add("SKU_NOSPACES,SKU_MANUFACTURER");
		linesWordsWithManufacs.add("SKU_NOSPACES_AND_MANUFACTURER");
		String skuNoSpaces = "";
		while (shopilaWebRS.next()){
			skuNoSpaces = shopilaWebRS.getString("SKU_NOSPACES");
			linesWords.add(skuNoSpaces+","+shopilaWebRS.getString("SKU_MANUF"));
			linesWordsWithManufacs.add(shopilaWebRS.getString("MANUFACTURER")+ " " +skuNoSpaces);
		}
		try {
			this.saveSupplierFile(ShopilaFeeds.GOOGLEADWORDS,"google_adwords","csv",linesWords);
			this.saveSupplierFile(ShopilaFeeds.GOOGLEADWORDS,"google_adwords_manufacturers","csv",linesWordsWithManufacs);

		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		shopilaDL.close();
	}

	/**
	 * Generates upload file to EBay Turbo Lister
	 * @param marketPlaceNamefilePath
	 * @throws SQLException
	 */
	public void generateEbayTurboListerFile() throws SQLException{
		StringBuffer sb = new StringBuffer();
		sb.append(("Action(CC=Cp1252),SiteID,Format,Title,SubTitle,Custom Label,Category,Category2,StoreCategory,StoreCategory2,Quantity,LotSize,Currency,StartPrice,BuyItNowPrice,ReservePrice,InsuranceOption,InsuranceFee,PackagingHandlingCosts,Duration,PrivateAuction,Country,ProductIDType,ProductIDValue,ItemID,Description,Counter,PicURL,BoldTitle,Featured,GalleryType,Highlight,Border,GiftIcon,GiftExpressShipping,GiftShipToRecipient,GiftWrap,SalesTaxPercent,SalesTaxState,ShippingInTax,UseTaxTable,PostalCode,ApplyShippingDiscount,VATPercent,Location,Region,NowandNew,ImmediatePayRequired,PayPalAccepted,PayPalEmailAddress,PaymentInstructions,CashOnPickupAccepted,CCAccepted,AmEx,Discover,VisaMastercard,COD,CODPrePayDelivery,PostalTransfer,MOCashiers,PersonalCheck,MoneyXferAccepted,MoneyXferAcceptedinCheckout,PaymentOther,OtherOnlinePayments,PaymentSeeDescription,Escrow,ShippingType,ShipFromZipCode,ShippingIrregular,ShippingPackage,WeightMajor,WeightMinor,WeightUnit,CharityID,CharityName,DonationPercentage,ShippingService-1:Option,ShippingService-1:Cost,ShippingService-1:AdditionalCost,ShippingService-1:Priority,ShippingService-2:Option,ShippingService-2:Cost,ShippingService-2:AdditionalCost,ShippingService-2:Priority,ShippingService-3:Option,ShippingService-3:Cost,ShippingService-3:AdditionalCost,ShippingService-3:Priority,GetItFast,DispatchTimeMax,IntlShippingService-1:Option,IntlShippingService-1:Cost,IntlShippingService-1:AdditionalCost,IntlShippingService-1:Locations,IntlShippingService-1:Priority,IntlShippingService-2:Option,IntlShippingService-2:Cost,IntlShippingService-2:AdditionalCost,IntlShippingService-2:Locations,IntlShippingService-2:Priority,IntlShippingService-3:Option,IntlShippingService-3:Cost,IntlShippingService-3:AdditionalCost,IntlShippingService-3:Locations,IntlShippingService-3:Priority,PaisaPayAccepted,DigitalDeliveryDetails.Method,DigitalDeliveryDetails.Requirements,DigitalDeliveryDetails.Instructions,DigitalDeliveryDetails.URL,BasicUpgradePackBundle,ValuePackBundle,ProPackPlusBundle,BestOffer,AutoDecline,MinBestOfferPrice,BestOfferRejectMessage,LocalListingDistance,SkypeChat,SkypeVoice,SkypeName,SkypeEnabled,SkypeOption,SkypeID,ShipToRegistrationCountry,ZeroFeedbackScore,MinimumFeedbackScore,MaximumUnpaidItemStrikes,MaximumItemCount,MaximumItemMinimumFeedbackScore,LinkedPayPalAccount,VerifiedUser,VerifiedUserMinimumFeedbackScore,DisableBuyerRequirements,ContactPrimaryPhone,ContactSecondaryPhone,A:Return Policy Details".replace(",","\t")));
				
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet ebayRS = shopilaDL.select("SELECT * FROM SHOPILA_MARKET_PLACES_UPLOADS_EBAY");
			  				
		List<String> lines = new Vector<String>();
		lines.add(sb.toString());
		
		String desc = null, title = null, ebayLine = "", imageName = null;
		while (ebayRS.next()) {
			desc = ebayRS.getString("DESCRIPTION");
			
			if (desc != null){
				if (desc.contains("<span style=\"font: 12px arial; color : #000000; text-decoration : none;\">")){					             
					desc = desc.substring(("<span style=\"font: 12px arial; color : #000000; text-decoration : none;\">").length()+2);
					desc = "<span style=\"font: 12px arial; color : #000000; text-decoration : none;\">" + desc;
				} else            
				if (desc.contains("<span style=\"font: 12px arial; color :  000000; text-decoration : none;\">")){
					desc = desc.substring(("<span style=\"font: 12px arial; color : 000000; text-decoration : none;\">").length()+3);
					desc = "<span style=\"font: 12px arial; color : #000000; text-decoration : none;\">" + desc;
				} else
				if (desc.contains("<span style=\"font: 12px arial; color : 000000; text-decoration : none;\">")){
					desc = desc.substring(("<span style=\"font: 12px arial; color : 000000; text-decoration : none;\">").length()+2);
					desc = "<span style=\"font: 12px arial; color : #000000; text-decoration : none;\">" + desc;
				} 
			}
			desc = desc.replace("\t","");
			title = ebayRS.getString("TITLE");
			
			desc = "<font size=3 color=#0000ff><b>"+title+"</b></font><BR><BR>" +
					"<center><img src=http://www.shopila.com/admin/images/oscommerce.gif></center>"+
					"<dir><Br>We offer the best in " +
					"consumer electronics at the lowest possible prices. " +
					"We work with the largest electronics distributors in the " +
					"world to bring you the best selection at great prices. We are " +
					"dedicated to insuring your 100% satisfaction!<BR><BR>" +
					"<font size=3 color=#00ff00><b>This item is Brand New Item! " +
					"Factory Sealed!</b></font><BR><BR>" +
					"<b><font color=#0000ff size=4>We will ship immediately with UPS! " +
					"Tracking number will be provided by email!</font></b>" +
					"</dir>" +
					"<font size=3><b>Item Description</b></font><BR><BR><dir>"+desc+"</dir>"+
					"<font size=3><b>Auction Details:</b></font>"+
					"<dir>" +
					"<li>We accept Credit cards through Paypal;"+ 
					"<li>Credit card payment orders are shipped to the billing" +
					"address only! (address on file with credit card issuer & cannot " +
					"be a PO box);"+
					"<li>Paypal.com: Confirmed Address only. An email with instructions " +
					"will be sent after auction end;"+
					"<li>No international orders or bidders! Auctions are open to US " +
					"residents who wish to ship within the United States. Moreover, no APO/FPO " +
					"addresses, neither PO Boxes;"+
					"<li>UPS Ground shipping for 48 states only (excludes HI, AK, PR);"+
					"<li>Orders shipped within New York State must pay 8.625% on " +
					"combined total of auction & shipping.</dir>";
			
			ebayLine = "Add,US,StoresFixedPrice,[TITLE],,,[CATEGORY],,2,0,[QUANTITY],,USD,[PRICE],,,,,0,30,0,US,,,,[DESCRIPTION],,[IMAGE_URL],0,0,None,0,0,0,0,0,0,,,,,[ZIPCODE],0,,,0,,1,1,paypal@shopila.com,,,,,,,,,,,,,,,,0,,Calculated,[ZIPCODE],,PackageThickEnvelope),[WEIGHT],,,,,,3,,,1,,,,,,,,,,1,,,,,,,,,,,,,,,,,,,,,,0,,,,,,,,,,,,,,,,,,,0,,,1,|US|||,|US|||,";
			ebayLine = ebayLine.replace(",","\t");
			
			imageName = ebayRS.getString("IMAGE_NAME");
			
			ebayLine = ebayLine.replace("[TITLE]",title);
			ebayLine = ebayLine.replace("[CATEGORY]",ebayRS.getString("CATEGORY"));
			ebayLine = ebayLine.replace("[QUANTITY]","1");
			ebayLine = ebayLine.replace("[PRICE]",ebayRS.getString("STARTPRICE"));
			ebayLine = ebayLine.replace("[DESCRIPTION]",(desc == null)?"":desc);
			ebayLine = ebayLine.replace("[IMAGE_URL]",(imageName.equals("no"))?"":"http://www.shopila.com/images/"+imageName);
			ebayLine = ebayLine.replace("[ZIPCODE]",ebayRS.getString("POSTALCODE"));
			ebayLine = ebayLine.replace("[WEIGHT]",ebayRS.getString("WEIGHTMAJOR"));
								 
			lines.add(ebayLine);
			ebayLine = "";			
		}

		try {
			this.saveSupplierFile(ShopilaFeeds.EBAY,"ebay_upload_automated_list","txt",lines);
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		shopilaDL.close();				
	}
	
	/**
	 * This uses the FILE_DATE_FORMAT constant to define the format for the time stamp
	 * @return the time stamp format for the supplier for the current Date() value  
	 */
	public static String getFileTimeStampFormat(){
		return getFileTimeStampFormat(new Date());
	}
	
	/**
	 * This uses the FILE_DATE_FORMAT constant to define the format for the time stamp
	 * @param date
	 * @return the time stamp format for the supplier file for the date provided
	 */
	private static String getFileTimeStampFormat(Date date){
		DateFormat fmt = new SimpleDateFormat(FILE_DATE_FORMAT);		
		return fmt.format(date);
	}
	
	private static String generateFileNameWithTimeStamp(ShopilaFeeds feedPath, String fileName, String fileExtension){
		return feedPath.toString()+fileName+"_"+getFileTimeStampFormat()+"."+fileExtension;
	}
	
	/**
	 * Saves the supplier file represented by the lines to a given filePath, using the fileName, fileExtension.
	 * @param marketPlaceNamefilePath
	 * @param fileName
	 * @param fileExtension
	 * @param lines
	 * @throws UnsupportedEncodingException
	 * @throws IOException
	 */
	private void saveSupplierFile(ShopilaFeeds feedPath, String fileName, String fileExtension, List<String> lines) throws UnsupportedEncodingException, IOException {
		
		//this is the setup to check if the directories exist in the system... If not, 
		//create all the directories needed to create the final file there.
		feedPath.setupDirectories();	
		FileManagerController.getInstance().saveFile(generateFileNameWithTimeStamp(feedPath,fileName,fileExtension),lines);			
	}
	
	public void mergeFeederFiles(ShopilaFeeds feeder, String mainFileName, final String filesExtension) throws UnsupportedEncodingException, IOException {
		
		final String fileName = mainFileName;
		final String path = feeder + "";
		final String file = path + fileName;
				      	
		String mainFile = file;
	    File dir = new File(path);  	
    	
    	String[] fileToAdd = dir.list(new FilenameFilter(){    		    		
			public boolean accept(File dir, String name) {
				return !name.equals(fileName) && name.endsWith(filesExtension);
			}    		
    	});
    	
    	Arrays.sort(fileToAdd);
    	List<String> lines = null;
    	
    	for (String fileNameFromDir : fileToAdd){
    		System.out.println(fileNameFromDir);
    		lines = TextFileManager.getInstance().getFileLines(path+fileNameFromDir,"\"","");
    		TextFileManager.getInstance().appendTextLinesToFile(mainFile,lines);    		
    	}
	}
	
	public static void main(String[] args) {
		GenerateUploadFiles.ShopilaFeeds f = ShopilaFeeds.SELLERCENTRAL;
		f.setupDirectories();
	}
}
