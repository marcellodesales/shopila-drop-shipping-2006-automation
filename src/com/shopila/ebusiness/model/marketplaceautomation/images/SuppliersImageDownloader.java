package com.shopila.ebusiness.model.marketplaceautomation.images;

import com.shopila.ebusiness.controller.automation.SuppliersImageToShopilaController;
import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.image.ImageWriter;
import com.shopila.global.network.Downloader;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SuppliersImageDownloader {

	private static final SuppliersImageToShopilaController sitsc = SuppliersImageToShopilaController.getInstance();
	private static int alreadyMovedCount = 0;
	private static int movedImagesCount = 0;
	
	/**
	 * Singleton instance...
	 */
	private static SuppliersImageDownloader singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private SuppliersImageDownloader() {
	}

	/**
	 * @return SuppliersImageDownloader Returns an instance of this singleton.
	 */
	public synchronized static SuppliersImageDownloader getInstance() {
		if (singleton == null) {
			singleton = new SuppliersImageDownloader();
		}
		return singleton;
	}
	
	public void downloadAllSuppliersImages(){
		try {
//			this.downloadDandHImages();
			this.downloadDBLImages();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void downloadDandHImages() throws ClassNotFoundException, SQLException, IOException{
		
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SUPPLIER_IMAGES_DANDH_DOWNLOAD");	
		
		String image = "", newImage = "";
		String imagesDir = SuppliersImagesManager.IMAGES_CENTER_DIR_SUPPLIERS+"dandh\\downloaded\\";
		System.out.println("Starting to download D&H images and renaming...");
		ImageWriter iw = ImageWriter.getInstance(imagesDir);
	
		while (supplierRS.next()) {
			try {
				image = supplierRS.getString("IMAGE");
				newImage = image.substring(image.indexOf("DH")).substring(2);
				
				image = "http://www.dandh.com/htm/imagesProd/"+newImage;
				
				System.out.println();
				System.out.println("Analysing the image described as "+ image+"...");
				if (!(new File(imagesDir+newImage)).exists()){
					if (Downloader.fileExists(new URL(image))){
						iw.saveImageFromURL(image,newImage.toLowerCase());
						System.out.println("--> File "+image);
						System.out.println("--> Successfully downloaded and saved as "+imagesDir+newImage);
						movedImagesCount++;
					} else System.out.println("--> File does not exist on "+image);
					
				} else {
					System.out.println("--> Image "+newImage+" already exists on Central");
					alreadyMovedCount++;
				}
			} catch (Exception fnfe) {
				//The file was not found on the remote URL
				continue;
			}			
			System.out.println("Downloaded Images: "+movedImagesCount);
			System.out.println("Images already on Central: "+alreadyMovedCount);
		}
		shopilaDL.close();
	}	
	
	private void downloadDBLImages() throws ClassNotFoundException, SQLException, IOException{
		
		DatabaseLayer shopilaDL = RepositoriesFactory.getInstance().getShopilaRepository();		
		ResultSet supplierRS = shopilaDL.storedProcedure("SP_SUPPLIER_IMAGES_DBL_DOWNLOAD");	
		
		String image = "", newImage = "";
		String imagesDir = SuppliersImagesManager.IMAGES_CENTER_DIR_SUPPLIERS+"dbl\\downloaded\\";
		System.out.println("Starting to download DBL images and renaming...");
		ImageWriter iw = ImageWriter.getInstance(imagesDir);
	
		while (supplierRS.next()) {
			try {
				newImage = supplierRS.getString("IMAGE");
				image = "http://images.shopdbl.com/images/catalog/large/"+newImage;
				
				System.out.println();
				System.out.println("Analysing the image described as "+ image+"...");
				if (!(new File(imagesDir+newImage)).exists()){
					if (Downloader.fileExists(new URL(image))){
						iw.saveImageFromURL(image,newImage.toLowerCase());
						System.out.println("--> File "+image);
						System.out.println("--> Successfully downloaded and saved as "+imagesDir+newImage);
						movedImagesCount++;
					} else System.out.println("--> File does not exist on "+image);
					
				} else {
					System.out.println("--> Image "+newImage+" already exists on Central August");
					alreadyMovedCount++;
				}
			} catch (Exception fnfe) {
				//The file was not found on the remote URL
				continue;
			}			
			System.out.println("Downloaded Images: "+movedImagesCount);
			System.out.println("Images already on Central: "+alreadyMovedCount);
		}
		shopilaDL.close();
	}		
	
	public static void main(String[] args) {
		try {
			SuppliersImageDownloader.getInstance().downloadDandHImages();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
