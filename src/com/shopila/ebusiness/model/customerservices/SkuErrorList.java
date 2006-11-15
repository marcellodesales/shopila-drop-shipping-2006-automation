package com.shopila.ebusiness.model.customerservices;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles;
import com.shopila.global.excelgeneration.ExcelCreator;

public final class SkuErrorList {
	
	private static final String xlsFilePath = GenerateUploadFiles.ShopilaFeeds.CUSTOMERSERVICES + "CUSTOMER_SERVICES_SKU_ERROR.xls";
	
	private SkuErrorList(){	
	}
	
	public static void loadAndUpdateSkuProblems(){
				
		File a = new File(xlsFilePath);
		HSSFWorkbook wbFrom = null;				       
		try {						
			wbFrom = new HSSFWorkbook(new FileInputStream(a));								
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		HSSFSheet sheetFrom = wbFrom.getSheetAt(0);       // first sheet			
		Map<String,String> rowValue = null;
		
		HSSFRow rFrom = sheetFrom.getRow(0);
		HSSFCell c = null;		
		int rowsNumber = sheetFrom.getLastRowNum() + 1;
		//Needs to first save the list of the column names
		//to be used as the header of the hashmap
		rowCount:
		for (int row = 1; row < rowsNumber; row++) {
			
			Runtime r = Runtime.getRuntime();			
			r.gc(); //free up some memory						
			rFrom = sheetFrom.getRow(row);			
			
			rowValue = new Hashtable<String,String>();
			String cellTextValue = "";
			c = (HSSFCell)rFrom.getCell((short)3);
			if (c.getStringCellValue().equalsIgnoreCase("YES"))
				continue rowCount;
			else {
				columns:
				for (int i = 0; i < 3; i++) {				
					 c = (HSSFCell)rFrom.getCell((short)i);
					if (c == null) {
						continue columns;
					}				
					if (c.getCellType() == HSSFCell.CELL_TYPE_STRING)
						cellTextValue = c.getStringCellValue();
					else 
					if (c.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
						cellTextValue = ""+c.getNumericCellValue();
						cellTextValue = (cellTextValue.equals("")) ? "0" : cellTextValue;					
					}
					switch (i) {
					case 0:
						rowValue.put("SKU_SHOPILA",cellTextValue);
						break;
					case 1:
						rowValue.put("REASON",cellTextValue);
						break;
					case 2:
						rowValue.put("DATE",cellTextValue);
						break;
	//				case 3:
	//					rowValue.put("DESCRIPTION",cellTextValue);
	//					break;
					}
				}				
				SkuProblem sp = new SkuProblem(rowValue.get("SKU_SHOPILA"),rowValue.get("REASON"),rowValue.get("DATE"));
				if (!sp.isAlreadyRegistered()){
					try {
						sp.registerSkuProblem();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				c = (HSSFCell)rFrom.getCell((short)3);
				c.setCellValue("YES");
			}
		}
		try {
			ExcelCreator ec = new ExcelCreator(xlsFilePath,wbFrom);
			ec.saveFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}	
	
	public static void main(String[] args) {
		SkuErrorList.loadAndUpdateSkuProblems();
	}
}