package com.shopila.ebusiness.controller.automation;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;

import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles;
import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles.ShopilaFeeds;

public class ShopilaToMarketplacesController {

	/**
	 * Singleton instance...
	 */
	private static ShopilaToMarketplacesController singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private ShopilaToMarketplacesController() {

	}

	/**
	 * @return ShopilaToMarketplacesController Returns an instance of this singleton.
	 */
	public synchronized static ShopilaToMarketplacesController getInstance() {
		if (singleton == null) {
			singleton = new ShopilaToMarketplacesController();
		}
		return singleton;
	}
	
	/**
	 * Generates the file from the Shopila Database to Amazon.com
	 * @param filePath
	 * @throws SQLException
	 */
	public void generateAmazonFeed(Boolean completeForLowestPrices) throws SQLException{
		GenerateUploadFiles.getInstance().generateAmazonFile(completeForLowestPrices);
	}
	
	public void generateAmazonSellerCetralFeed() throws SQLException{
		GenerateUploadFiles.getInstance().generateAmazonSellerCentralFile();
	}
	
	public void generateDeleteAmazonSellerCentralFeed() throws SQLException {
		GenerateUploadFiles.getInstance().generateAmazonSellerCentralDeleteFile();
	}
	
	public void generateInventoryReports() throws SQLException{
		GenerateUploadFiles.getInstance().generateShopilaProductsCostsReport();
	}
	
	/**
	 * Generates the file for the Shopila.com SQL database
	 * @param filePath
	 * @throws SQLException
	 */
	public void generateShopilaComInventoryFeed() throws SQLException {
		GenerateUploadFiles.getInstance().generateShopilaInventoryFiles();
	}
	
	/**
	 * Generates the file with new items for the Shopila.com SQL database
	 * @param filePath
	 * @throws SQLException
	 */
	public void generateShopilaComNewFeeds() throws SQLException {
		GenerateUploadFiles.getInstance().generateShopilaNewAdditionsFiles();
	}
	
	/**
	 * Generates the file with the lowest prices from Amazon to Shopila.com 
	 * @param filePath
	 * @throws SQLException
	 */
	public void generateShopilaAmazonLowestPricesWebsiteFeeds() throws SQLException {
		GenerateUploadFiles.getInstance().generateShopilaAmazonLowestPrices();
	}
	
	
	public void generateEbayFeed() throws SQLException {
		GenerateUploadFiles.getInstance().generateEbayTurboListerFile();
	}
	
	public void generateGoogleAdwords() throws SQLException {
		GenerateUploadFiles.getInstance().generateGoogleAdwords();
	}
	
	public void generateMergedFiles(ShopilaFeeds feeder, String mainFileName, String filesExtension) throws SQLException, UnsupportedEncodingException, IOException {
		GenerateUploadFiles.getInstance().mergeFeederFiles(feeder,mainFileName,filesExtension);
	}
}
