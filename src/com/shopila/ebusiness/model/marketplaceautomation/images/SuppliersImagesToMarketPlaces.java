package com.shopila.ebusiness.model.marketplaceautomation.images;

import com.shopila.ebusiness.model.marketplaceautomation.images.SuppliersImagesManager.SupplierImageEnum;
import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.FileManagerController;
import com.shopila.global.filemanager.text.TextFileManager;
import com.shopila.global.network.Downloader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.Vector;

public class SuppliersImagesToMarketPlaces {

	private int numberOfProducts;
	/**
	 * Singleton instance...
	 */
	private static SuppliersImagesToMarketPlaces singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private SuppliersImagesToMarketPlaces() {
	}

	/**
	 * @return SuppliersImagesToMarketPlaces Returns an instance of this singleton.
	 */
	public synchronized static SuppliersImagesToMarketPlaces getInstance() {
		if (singleton == null) {
			singleton = new SuppliersImagesToMarketPlaces();
		}
		return singleton;
	}
	
	/**
	 * @param supplierDir
	 * @param supplierCodePrefix
	 * @param listSelectedFile is the file on the directory of the centralized images 
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public static void centralizeImagesForShopilaSite(SupplierImageEnum supplierEnum, String listSelectedFile, String extension, boolean inLowerCase) throws ClassNotFoundException, SQLException{
		
		Map<String,File> listFiles = FileManagerController.getInstance().getFileListFromDirectory(supplierEnum.getImageRepositoryFrom(),SuppliersImagesCentralizer.getDefaultImageFilter(extension));
		
		ResultSet supplierRS = SuppliersImagesManager.sitsc.getProductListFromSupplier(listSelectedFile,supplierEnum.getCode());
		String originalImageName = "", code = "";
		
		System.out.println("Starting renaming images...");				
		while (supplierRS.next()) {	
			
			code = supplierRS.getString("code");
			if (code == null || !code.substring(0,3).equals(supplierEnum.getCode())) 
				continue;
			
			originalImageName = supplierRS.getString("reid");			
			if (originalImageName == null)
				continue;			
			originalImageName = originalImageName.substring(2);
			
			if (inLowerCase) 
				originalImageName = originalImageName.toLowerCase();
			else 
				originalImageName = originalImageName.toUpperCase();
			
			originalImageName = originalImageName + extension;
			
			File file = listFiles.get(originalImageName);
			System.out.println(originalImageName);
			
			if (!(file == null)){
				System.out.println("renaming... ");
				
				File newFile = new File(supplierEnum.getImageRepositoryTo()+originalImageName);
				
				try {
					if (FileManagerController.getInstance().copyFile(file,newFile))
						System.out.println(file.getName()+": Moved Successfully! as "+newFile);
					else System.out.println("Error: "+file+" not moved...");
				} catch (IOException e) {
					System.out.println("Error: "+e.getMessage());
				}
				
			} else System.out.println("Image not found for product SKU: "+originalImageName);
		}						
	}
	
	/**
	 * @param supplierImageEnum
	 * @param listSelectedFile
	 * @param extension
	 * @param inLowerCase
	 * @throws SQLException
	 * @throws ClassNotFoundException
	 */
	private void updateImageListOfSupplier(SupplierImageEnum supplierImageEnum, String listSelectedFile, String extension, boolean inLowerCase) throws SQLException, ClassNotFoundException{		
		Map<String,File> listFiles = FileManagerController.getInstance().getFileListFromDirectory(supplierImageEnum.getImageRepositoryFrom(),SuppliersImagesCentralizer.getDefaultImageFilter(extension));		
		
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure(supplierImageEnum.getStoredProcedureString());
		
		String originalImageName = "", skuUpc = "";		
		System.out.println("Starting renaming images...");				
		
		DatabaseLayer shopilaUpdate = RepositoriesFactory.getInstance().getNewShopilaRepository();
		shopilaUpdate.setAutoCommit(false);
		
		shopilaUpdate.setPS(supplierImageEnum.getStoredProcedureUpdateString());
		
		System.out.println(supplierImageEnum.getStoredProcedureString());                  
		while (supplierRS.next()) {	
			
			skuUpc = supplierRS.getString("SKU_UPC");	
			originalImageName = supplierRS.getString("IMAGE");			
						
			String nameLower = (originalImageName.toLowerCase()+extension).replace("-","");
			String nameUpper = (originalImageName.toUpperCase()+extension).replace("-","");
			File fileLowerCase = listFiles.get(nameLower);					
			File file = (fileLowerCase != null) ? fileLowerCase : listFiles.get(nameUpper);
			
			if (file != null){ 
				shopilaUpdate.setStringValuePS(1,skuUpc);
				shopilaUpdate.setStringValuePS(2,file.getName());
				shopilaUpdate.addBatchPS();				
				System.out.println("Inserted to batch #="+ ++numberOfProducts +" from "+skuUpc+" file "+file.getName());			
			} else System.out.println("Image not found for SKU "+skuUpc);			
		}
		System.out.println();
		System.out.println("READY TO EXECUTE THE BATCH FROM THE SUPPLIER: "+supplierImageEnum.getSupplierName());
		System.out.println(supplierImageEnum.getStoredProcedureUpdateString());
		shopilaUpdate.executeBatch();
		shopilaUpdate.commitTransaction();
		
		shopilaDL.close();
		shopilaUpdate.close();
		
		
		System.out.println("Finished");
	}
	
/*	private void updateImageListOfSupplierDANDH() throws SQLException, ClassNotFoundException{		
		final String extension = ".jpg";
		//Map<String,File> listFiles = FileManagerController.getInstance().getFileListFromDirectory(supplierImageEnum.getImageRepositoryFrom(),SuppliersImagesCentralizer.getDefaultImageFilter(extension));		
		Map<String,File> listFiles = FileManagerController.getInstance().getFileListFromDirectory("K:\\suppliers data\\centralized-images\\suppliers\\dandh",SuppliersImagesCentralizer.getDefaultImageFilter(extension));
		
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SUPPLIER_IMAGES_DANDH");				
		
		String originalImageName = "", skuUpc = "";		
		System.out.println("Starting renaming images...");				
		
		DatabaseLayer shopilaUpdate = RepositoriesFactory.getInstance().getNewShopilaRepository();
		shopilaUpdate.setAutoCommit(false);
		shopilaUpdate.setPS("INSERT INTO SHOPILA_SUPPLIERS_DATA_IMAGES_DANDH VALUES (?,?)");
		
		while (supplierRS.next()) {	
			
			skuUpc = supplierRS.getString("SKU_UPC");						
			originalImageName = supplierRS.getString("IMAGE").replace("http://www.inventorysource.com/images/dh/DH","");			
						
			File fileUpperCase = listFiles.get(originalImageName.toUpperCase());					
			File file = (fileUpperCase != null) ? fileUpperCase : listFiles.get(originalImageName.toLowerCase());
			
			if (file != null){ 
				shopilaUpdate.setStringValuePS(1,skuUpc);
				shopilaUpdate.setStringValuePS(2,file.getName());
				shopilaUpdate.addBatchPS();				
				System.out.println("Inserted to batch #="+ ++numberOfProducts +" from supplier "+file);			
			} else System.out.println("Image not found for SKU "+originalImageName);			
		}
		System.out.println();
		System.out.println("READY TO EXECUTE THE BATCH FROM THE SUPPLIER: ");
		
		shopilaUpdate.executeBatch();
		shopilaUpdate.commitTransaction();
		
		shopilaDL.close();
		shopilaUpdate.close();			
	}
*/	
	public void generateSQLImagesForSupplier(SupplierImageEnum supplier, String extension) throws SQLException{	
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_MARKETPLACES_IMAGES_SHOPILA");				
		String  code = "";		
		Map<String,String> imageNames = new Hashtable<String, String>();		
		while (supplierRS.next()) {				
			code = supplierRS.getString("CODE");
			if (!code.equals(supplier.getCode()))
				continue;
			else imageNames.put(supplierRS.getString("IMAGE"), supplierRS.getString("PRODUCT_ID"));									
		}

		Map<String,File> listFiles = FileManagerController.getInstance().getFileListFromDirectory(supplier.getImageRepositoryTo(),SuppliersImagesCentralizer.getDefaultImageFilter(extension));		
		Iterator<File> iter = listFiles.values().iterator();

		List<String> sqls = new Vector<String>();
		String prodID = "", imageName = "";
		while (iter.hasNext()) {
			imageName = iter.next().getName();
			prodID = imageNames.get(imageName);
			if (prodID != null)			
				sqls.add("UPDATE products SET products_image='"+imageName.toLowerCase()+"' WHERE products_id="+prodID+";");				
		}
		
		if (sqls.size() > 0){
			try {
				TextFileManager.getInstance().saveFile("P:\\uploaded-files\\2006-03\\shopila\\sqls.txt",sqls);
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public void updateImagesListShopilaDB(){
		try {
			//this.updateImageListOfSupplier(SupplierImageEnum.DBL,"",".jpg",true);
			//this.updateImageListOfSupplier(SupplierImageEnum.PETRA,"",".JPG",false);
			//this.updateImageListOfSupplier(SupplierImageEnum.DANDH,"",".JPG",false);
			this.updateImageListOfSupplier(SupplierImageEnum.TBALL,"",".JPG",false);
			//this.updateImageListOfSupplierDANDH();
			//run for petra
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void selectImagesFromSuppliers(String listSelected) throws ClassNotFoundException, SQLException{
		SuppliersImagesToMarketPlaces.getInstance().centralizeImagesForShopilaSite(SupplierImageEnum.DANDH,listSelected,".jpg",true);
		//centralizeImagesForShopilaSite(SupplierImageEnum.DBL,listSelected,".jpg", false);		
		//centralizeImagesForShopilaSite(SupplierImageEnum.PETRA,listSelected,".jpg", true);				
	}
	
	/**
	 * Select the images from all the suppliers from the list of the upload. Based on the
	 * code of the supplier, the images are selected and moved to the upload directory.
	 * @throws SQLException
	 */
	public void finalizeImagesForUpload() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SHOPILA_NET_PROCESS_IMAGES_PRODUCTS_ADDITIONAL");				
		String prodID = "", code = "", image = "";
		
		List<String> list = new Vector<String>();
		List<String> notFound = new Vector<String>();
		
		while (supplierRS.next()) {	
			
			code = supplierRS.getString("CODE");
			prodID = supplierRS.getString("PRODUCT_ID");			
			image = supplierRS.getString("IMAGE");
			
			if (image.indexOf("http://www.dandh.com/htm/imagesprod/") != -1){
				image = image.replace("http://www.dandh.com/htm/imagesprod/","");
			}
			
			SupplierImageEnum supplierImageEnum = SupplierImageEnum.getSupplierImageEnum(code);

			File imageToCopy = new File(supplierImageEnum.getImageFullPathFrom(image));
			File newImageCopy = new File(supplierImageEnum.getImageFullPathTo(image));
						
			if (!newImageCopy.exists()){
				
				boolean additional = true;
				File imageAdditional = new File(supplierImageEnum.getImageRepositoryTo()+"upload\\"+image);
				if (additional) 
					newImageCopy = imageAdditional; 
				
				try {
					if (FileManagerController.getInstance().copyFile(imageToCopy,newImageCopy)){
						System.out.println(imageToCopy.getName()+": Copied Successfully! as "+newImageCopy.getName());
						list.add("UPDATE products SET products_image = '"+image+"' WHERE products_id = "+prodID+";");
						
					} else System.out.println("Error: "+imageToCopy+" not moved...");

				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					String a = "Not Found: ("+imageToCopy.getName()+") to be "+newImageCopy.getName();
					System.out.println(a);
					notFound.add(a);
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			} else System.out.println("Image "+newImageCopy.getName()+" already exists on central!");
		}
		try {
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-10/shopila/UPDATE_NEW_IMAGES.SQL",list);
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-10/shopila/NotfoundImages.txt",notFound);
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void finalizeImagesForUploadYahoo() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SHOPILA_NET_PROCESS_SQLS_IMAGES_PRODUCTS_YAHOO");				
		String prodID = "", code = "", image = "", skuUpc="";
		
		List<String> list = new Vector<String>();
		List<String> notFound = new Vector<String>();
		
		while (supplierRS.next()) {	
			
			code = supplierRS.getString("CODE");
			prodID = supplierRS.getString("PRODUCT_ID");			
			image = supplierRS.getString("IMAGE");
			skuUpc = supplierRS.getString("SKU_UPC");
			
			if (image.indexOf("http://www.dandh.com/htm/imagesprod/") != -1){
				image = image.replace("http://www.dandh.com/htm/imagesprod/","");
			}
			
			SupplierImageEnum supplierImageEnum = SupplierImageEnum.getSupplierImageEnum(code);

			File imageToCopy = new File(supplierImageEnum.getImageFullPathFrom(image));
			String yahooImage = skuUpc + "." + image.substring(image.length()-3,image.length()); 
			File newImageCopy = new File(supplierImageEnum.getImageFullPathTo(yahooImage));
						
			if (!newImageCopy.exists()){
				
				try {
					if (FileManagerController.getInstance().copyFile(imageToCopy,newImageCopy)){
						System.out.println(imageToCopy.getName()+": Copied Successfully! as "+newImageCopy.getName());
						
					} else System.out.println("Error: "+imageToCopy+" not moved...");

				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					String a = "Not Found: ("+imageToCopy.getName()+") to be "+newImageCopy.getName();
					System.out.println(a);
					notFound.add(a);
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			} else System.out.println("Image "+newImageCopy.getName()+" already exists on central!");
		}
		try {
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-10/shopila/NotfoundImages.txt",notFound);
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * Select the images from all the suppliers from the list of the upload. Based on the
	 * code of the supplier, the images are selected and moved to the upload directory.
	 * @throws SQLException
	 */
	public void finalizeFromCSVUpload() throws SQLException{

		List fileList = null;
		try {
			fileList = TextFileManager.getInstance().getFileLines("P:/uploaded-files/2006/2006-04/shopila/products_images_upload.csv");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		StringTokenizer tokens = null;
		String prodID = "", code = "", image = "";
		
		List<String> imagesToFind = new Vector<String>();
		
		for (Iterator prodLine = fileList.iterator(); prodLine.hasNext();) {			
			String element = (String) prodLine.next();
			tokens = new StringTokenizer(element,",");
			
			try {
				prodID = tokens.nextToken();
				image = tokens.nextToken();
				code = tokens.nextToken();
			} catch (NoSuchElementException e){
				continue;
			}
			
			SupplierImageEnum supplierImageEnum = SupplierImageEnum.getSupplierImageEnum(code);

			File imageToCopy = new File(supplierImageEnum.getImageFullPathFrom(image));
			File newImageCopy = new File(supplierImageEnum.getImageFullPathTo(image));					
			
			if (!newImageCopy.exists()){
				
				boolean additional = true;
				File imageAdditional = new File(supplierImageEnum.getImageRepositoryTo()+"additions\\"+image);
				if (additional) 
					newImageCopy = imageAdditional; 
				
				if (imageToCopy.exists()){
					try {
						if (FileManagerController.getInstance().copyFile(imageToCopy,newImageCopy))
							System.out.println(imageToCopy.getName()+": Copied Successfully! as "+newImageCopy.getName());
						else System.out.println("Error: "+imageToCopy+" not moved...");
					} catch (IOException e) {
						System.out.println("Error: "+e.getMessage());
					}
				} else {
					
					SupplierImageEnum[] othersuppl = SupplierImageEnum.values();
					boolean found = false;
					for (int i = 0; i < othersuppl.length-1; i++) {
						if (othersuppl[i].getCode().equals("600"))
							continue;
						
						imageToCopy = new File(othersuppl[i].getImageFullPathFrom(image));
						newImageCopy = new File(othersuppl[i].getImageFullPathTo(image));	
						
						imageAdditional = new File(othersuppl[5].getImageRepositoryTo()+"additions\\"+image);
						if (additional) 
							newImageCopy = imageAdditional; 
						
						if (imageToCopy.exists()){
							try {
								if (FileManagerController.getInstance().copyFile(imageToCopy,newImageCopy))
									System.out.println(imageToCopy.getName()+": Found on the other supplier " +othersuppl[i].getCode()+ " Copied Successfully! as "+newImageCopy.getAbsolutePath());
								else System.out.println("Error: "+imageToCopy+" not moved...");
							} catch (IOException e) {
								System.out.println("Error: "+e.getMessage());
							}							
						} else {
							System.out.println(imageToCopy.getName()+" NO FOUND IN " +othersuppl[i].getCode()+ " SUPPLIER!!!");
						}												
					}
					
					if (!found){
						System.out.println();
						System.out.println("Image must be found!: "+imageToCopy);
						System.out.println();
						imagesToFind.add(imageToCopy.getAbsolutePath());
					}
				}
				
			} else System.out.println("Image "+newImageCopy.getName()+" already exists on central!");			
		}		
		try {
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-04/shopila/ImagesToFind.txt",imagesToFind);
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}	
	
	public void fixWebsiteImages() throws SQLException{
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet imagesRS = shopilaDL.storedProcedure("SP_SHOPILA_WEBSITE_IMAGES");				
		String prodID = "", code = "", image = "", imgFileName = "" ;
		
		List<String> list = new Vector<String>();
		List<String> listCheck = new Vector<String>();		
		List<String> log = new LinkedList<String>();
		
		int i = 0;
		while (imagesRS.next()){
			++i;
		}
		log.add("Number of Items: "+i);
		log.add("------------------");	
		imagesRS = shopilaDL.storedProcedure("SP_SHOPILA_WEBSITE_IMAGES");				
		
		boolean hasChanges = false;
		i = 0;
		while (imagesRS.next()) {	
			
			code = imagesRS.getString("CODE");		
			image = imagesRS.getString("IMAGE");
			prodID = imagesRS.getString("PRODUCT_ID");

			log.add("Image ("+ i+"): http://www.shopila.com/images/"+image);
			imgFileName = "http://www.shopila.com/images/"+image;
			try {
				if (!Downloader.fileExists(new URL(imgFileName))){
					log.add("Image ("+ i+"): not found. SQL for Image prepared and Directory lookup too.");
					System.out.println(i+": 404 NF: "+imgFileName);
					hasChanges = true;
					list.add("UPDATE products SET products_image = 'noimage.jpg' WHERE products_id = "+prodID+";");
					
					if (code.equals("600"))
						listCheck.add("K:\\suppliers data\\dandh\\"+image);
					else 
					if	(code.equals("400"))
						listCheck.add("K:\\suppliers data\\dbl\\images\\medium\\"+image);
					else
					if	(code.equals("300"))
						listCheck.add("K:\\suppliers data\\petra\\petra\\"+image);
					else 						
					if	(code.equals("200"))
						listCheck.add("K:\\suppliers data\\centralized-images\\suppliers\\tball\\"+image);						
					else
					if	(code.equals("100"))
						listCheck.add("Rothman image? Check... "+image);
				
				} else {
					log.add("Image ("+ i+"): exists. Don't touch!");
					System.out.println(i+": 200 OK: "+imgFileName);
				}
				
				if (hasChanges){
					System.out.println();
					System.out.println(i+" Saving file...");
					System.out.println();
					try {
						FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-07/shopila/UPDATE_IMAGES_REF.SQL",list);
						FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-07/shopila/CHECK_IMAGES_WITHOUT_REF.SQL",listCheck);
						log.add("Saving log file on ("+i+"): not found. SQL for Image prepared and Directory lookup too.");
						
					} catch (UnsupportedEncodingException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}			
					hasChanges = false;
				} else {
					System.out.println(i+" Not saved... No changes at all");
					log.add("Nothing to save at i = ("+i+").");
				}
				
			
				try {
					FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-07/shopila/FULL_LOG.TXT",log);
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			
			
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
		try {
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-07/shopila/UPDATE_IMAGES_REF.SQL",list);
			FileManagerController.getInstance().saveFile("P:/uploaded-files/2006/2006-07/shopila/CHECK_IMAGES_WITHOUT_REF.SQL",listCheck);
			log.add("Finished entire cycle... saving files to close...");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void main(String[] args) throws SQLException {		
		
		//SuppliersImagesToMarketPlaces.getInstance().updateImagesListShopilaDB();
		//TODO: ADD THIS METHOD OF CONNECTION TO THE DATABASE AS DEFAULT TO MS ACCESS CONNECTIONS
		/*try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            // set this to a MS Access DB you have on your machine
            String filename = "P:\\shopila-producs-inventory\\Shopila Database.mdb";
            String database = "jdbc:odbc:Driver={Microsoft Access Driver (*.mdb)};DBQ=";
            database+= filename.trim() + ";DriverID=22;READONLY=false}"; // add on to the end 
            // now we can get the connection from the DriverManager
            Connection con = DriverManager.getConnection(database ,"","");
            
            CallableStatement cs = con.prepareCall("{call SP_SUPPLIER_IMAGES_PETRA}");
    		cs.executeQuery();
        }


            catch (Exception e) {
            System.out.println("Error: " + e);
        }
		
		/*DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		 
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SUPPLIER_IMAGES_DBL");
		
		System.out.println("Testing Stored Procedures images...");						
		
		int i = 0;
		while (supplierRS.next()) {
			System.out.println(++i+": "+supplierRS.getString("SKU_UPC")+" "+supplierRS.getString("IMAGE"));
		}*/
	}
}
