package com.shopila.global.excelgeneration;

import com.shopila.global.filemanager.FileManagerController;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class ExcelToCSVConverter {

	/**
	 * Singleton instance...
	 */
	private static ExcelToCSVConverter singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private ExcelToCSVConverter() {
	}

	/**
	 * @return ExcelToCSVConverter Returns an instance of this singleton.
	 */
	public synchronized static ExcelToCSVConverter getInstance() {
		if (singleton == null) {
			singleton = new ExcelToCSVConverter();
		}
		return singleton;
	}
	
	/**
	 * Converts an XLS Excel file into textual file delimited by a new delimiter.
	 * @param xlsFilePath
	 * @param newCSVFilePath
	 * @param newDelimiter
	 * @throws IOException 
	 * @throws UnsupportedEncodingException 
	 */
	public void convert(String xlsFilePath, String newCSVFilePath, String newDelimiter) throws UnsupportedEncodingException, IOException {		
			
		File a = new File(xlsFilePath);
		System.out.println(a);
		HSSFWorkbook wbFrom = null;				       
		try {						
			wbFrom = new HSSFWorkbook(new FileInputStream(a));								
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("reading the xls sheets...");
		
		HSSFSheet sheetFrom = wbFrom.getSheetAt(0);       // first sheet		
				
		List<String> fileLines = new Vector<String>();
		String line = "";		
		//HSSFRow rFrom = null;
		HSSFCell c = null;
		int cellsNum = 0;		
		int rowsNumber = sheetFrom.getLastRowNum();		
		for (int row = 0; row < rowsNumber; row++) {
			
			Runtime r = Runtime.getRuntime();			
			r.gc(); //free up some memory			
			
			HSSFRow rFrom = sheetFrom.getRow(row);			
			cellsNum = rFrom.getLastCellNum();
			
			line = "";
			String numericValue = "";
			columns:
			for (int i = 0; i < cellsNum; i++) {
				
				 c = (HSSFCell)rFrom.getCell((short)i);
				if (c == null) {
					line += ",";
					continue columns;
				}
				
				if (c.getCellType() == HSSFCell.CELL_TYPE_STRING) 				  
					line += (c.getStringCellValue()+newDelimiter).trim().replace("\t","");
				else 
				if (c.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
					numericValue = ""+c.getNumericCellValue();
					numericValue = (numericValue.equals("")) ? "0" : numericValue; 
					line += numericValue+newDelimiter;	
				}
			}						
			line = line.substring(0,line.length()-1);			
			//System.out.println(line);
			fileLines.add(line);							
		}
		/*
		while(rowsFrom.hasNext()){
			
			Runtime r = Runtime.getRuntime();			
			r.gc(); //free up some memory			
			
			HSSFRow rFrom = (HSSFRow)rowsFrom.next();
			
			cellsNum = rFrom.getLastCellNum();
			
			line = "";
			String numericValue = "";
			columns:
			for (int i = 0; i < cellsNum; i++) {
				
				 c = (HSSFCell)rFrom.getCell((short)i);
				if (c == null) {
					line += ",";
					continue columns;
				}
				
				if (c.getCellType() == HSSFCell.CELL_TYPE_STRING) 				  
					line += (c.getStringCellValue()+newDelimiter).trim().replace("\t","");
				else 
				if (c.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
					numericValue = ""+c.getNumericCellValue();
					numericValue = (numericValue.equals("")) ? "0" : numericValue; 
					line += numericValue+newDelimiter;	
				}
			}						
			line = line.substring(0,line.length()-1);			
			//System.out.println(line);
			fileLines.add(line);							
		}					*/
		
		FileManagerController.getInstance().saveFile(newCSVFilePath,fileLines);
	}
	
	public static List<Map> getExcelInfo(){
		String xlsFilePath = "P:\\uploaded-files\\2006\\2006-11\\ERROR LIST.xls";
		
		File a = new File(xlsFilePath);
		System.out.println(a);
		HSSFWorkbook wbFrom = null;				       
		try {						
			wbFrom = new HSSFWorkbook(new FileInputStream(a));								
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("reading the xls sheets...");
		
		HSSFSheet sheetFrom = wbFrom.getSheetAt(0);       // first sheet		
				
		List<Map> fileLines = new LinkedList<Map>();		
		Map<String,String> rowValue = null;
		
		List<String> columnNames = new LinkedList<String>();
		
		//Getting the headers
		HSSFRow rFrom = sheetFrom.getRow(0);
		HSSFCell c = null;
		for (int i = 0; i < rFrom.getLastCellNum(); i++) {			
			c = (HSSFCell)rFrom.getCell((short)i);
			if (c == null) {
				break;
			}
			columnNames.add(c.getStringCellValue());
			System.out.println(c.getStringCellValue());
		}
		
		int cellsNum = 0;		
		int rowsNumber = sheetFrom.getLastRowNum();
		//Needs to first save the list of the column names
		//to be used as the header of the hashmap
		for (int row = 1; row < rowsNumber; row++) {
			
			Runtime r = Runtime.getRuntime();			
			r.gc(); //free up some memory			
			
			rFrom = sheetFrom.getRow(row);			
			cellsNum = rFrom.getLastCellNum();
			
			rowValue = new Hashtable<String,String>();
			String numericValue = "";
			columns:
			for (int i = 0; i < cellsNum; i++) {				
				 c = (HSSFCell)rFrom.getCell((short)i);
				if (c == null) {
					continue columns;
				}				
				if (c.getCellType() == HSSFCell.CELL_TYPE_STRING) 				  
					rowValue.put(columnNames.get(0),c.getStringCellValue());
				else 
				if (c.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
					numericValue = ""+c.getNumericCellValue();
					numericValue = (numericValue.equals("")) ? "0" : numericValue;
					rowValue.put(columnNames.get(0),numericValue);
				}
			}						
			fileLines.add(rowValue);						
		}		
		return fileLines;
	}
	
	public static void main(String[] args) {
		getExcelInfo().size();
	}
}
