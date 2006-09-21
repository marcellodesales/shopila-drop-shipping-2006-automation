package com.shopila.tests;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;

import junit.framework.JUnit4TestAdapter;

import org.junit.AfterClass;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import com.shopila.global.filemanager.FileManagerController;

public class TestSuppliersToShopila{
	
	private FileManagerController fmc;
	
	@BeforeClass
	public void setUpEverything() {
		this.fmc = FileManagerController.getInstance();
		//load the configuration file with info about the paths
		System.out.println("FIXTURE: Running the annotated setup with the BeforeClass annotation");
	}
	
	@AfterClass
	public void closeEverything() {
		System.out.println("TEARDOWN: Closing all the resources...");
	}
	
	@Test public void testSuppliersFiles(){
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
		final String date = format.format(new Date());  		
		
		Map<String, String> list = new TreeMap<String, String>();
		list.put("dandh","csv");
		list.put("dbl","csv");
		list.put("petra","csv");
		list.put("rothman","xls");
		list.put("tball","xls");
		list.put("techdata","txt");
		
		String fileName = "";
		for (String supplierName : list.keySet()){
			fileName = "P:\\supplier-access-data\\"+supplierName+"\\supplier-"+supplierName+"-"+date+"."+list.get(supplierName);
			System.out.println("Checking "+fileName);
			assertTrue(new File(fileName).exists());
		}						
	}
	
	/**
	 * Maintains compatibility with the old frameworks...
	 * @return a Test from this Junit4 version.
	 */
	public static junit.framework.Test suite(){
		return new JUnit4TestAdapter(TestSuppliersToShopila.class);
	}
}
