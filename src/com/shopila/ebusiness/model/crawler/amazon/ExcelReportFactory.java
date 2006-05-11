package com.shopila.ebusiness.model.crawler.amazon;

import com.shopila.global.excelgeneration.Cell;
import com.shopila.global.excelgeneration.CellFactory;
import com.shopila.global.excelgeneration.Coordinate;
import com.shopila.global.excelgeneration.ExcelCreator;
import java.io.IOException;
import java.util.Collection;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class ExcelReportFactory {

	/*
	 * Singleton instance...
	 */
	private static ExcelReportFactory singleton;

	private ExcelReportFactory() {
	}

	/*
	 * Get's an isntance of this singleton...
	 */
	public synchronized static ExcelReportFactory getInstance() {
		if (singleton == null) {
			singleton = new ExcelReportFactory();
		}
		return singleton;
	}
	
	public void createExcelReport(Collection<AmazonProduct> prods, String destinationXlsFile) throws IOException{
		
        HSSFWorkbook workBook = new HSSFWorkbook();

        // Create an Excel file.
        ExcelCreator excel = new ExcelCreator(destinationXlsFile, workBook);

        // Create an Excel sheet.
        HSSFSheet sheet = excel.createSheet("Amazon Lowest Prices");

        // Create the sku title cell.
        Cell cell = CellFactory.getInstance().createCell(new Coordinate(0, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell.setValue("SKU");
        excel.createCell(sheet, cell);
        // Create the asin title cell.
        Cell cell2 = CellFactory.getInstance().createCell(new Coordinate(1, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell2.setValue("ASIN");
        excel.createCell(sheet, cell2);
        // Create the price title cell.
        Cell cell3 = CellFactory.getInstance().createCell(new Coordinate(2, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell3.setValue("SHOPILA_PRICE");
        excel.createCell(sheet, cell3);
        // Create the lowest price title cell.
        Cell cell4 = CellFactory.getInstance().createCell(new Coordinate(3, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell4.setValue("AMAZON_LOWEST_PRICE");
        excel.createCell(sheet, cell4);

        int i = 1;
		for (AmazonProduct prod : prods) {

	        // Create the sku title cell.
	        Cell cellSku = CellFactory.getInstance().createCell(new Coordinate(0, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellSku.setValue(prod.getSKU());
	        excel.createCell(sheet, cellSku);
	        // Create the asin title cell.
	        Cell cellAsin = CellFactory.getInstance().createCell(new Coordinate(1, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellAsin.setValue(prod.getASIN());
	        excel.createCell(sheet, cellAsin);
	        // Create the price title cell.
	        Cell cellPrice = CellFactory.getInstance().createCell(new Coordinate(2, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellPrice.setValue(String.valueOf(prod.getPrice()));
	        excel.createCell(sheet, cellPrice);
	        // Create the lowest price title cell.
	        Cell cellLowest = CellFactory.getInstance().createCell(new Coordinate(3, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellLowest.setValue(String.valueOf(prod.getLowestPrice()));
	        excel.createCell(sheet, cellLowest);	        
			i++;
		}        
  
        excel.saveFile();
        System.out.println("Amazon Lowest Prices XLS Saved!");		
	}
	
	public void createAmazonTitleExcelReport(Collection<AmazonProduct> prods, String destinationXlsFile) throws IOException{
		
        HSSFWorkbook workBook = new HSSFWorkbook();

        // Create an Excel file.
        ExcelCreator excel = new ExcelCreator(destinationXlsFile, workBook);

        // Create an Excel sheet.
        HSSFSheet sheet = excel.createSheet("Lowest Prices and Titles");

        // Create the sku title cell.
        Cell cell = CellFactory.getInstance().createCell(new Coordinate(0, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell.setValue("SKU");
        excel.createCell(sheet, cell);
        // Create the asin title cell.
        Cell cell2 = CellFactory.getInstance().createCell(new Coordinate(1, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell2.setValue("TITLE");
        excel.createCell(sheet, cell2);
        // Create the price title cell.
        Cell cell3 = CellFactory.getInstance().createCell(new Coordinate(2, 0),Cell.CELL_RESULT_HEADER,workBook);
        cell3.setValue("CATEGORY");
        excel.createCell(sheet, cell3);

        int i = 1;
		for (AmazonProduct prod : prods) {

	        // Create the sku title cell.
	        Cell cellSku = CellFactory.getInstance().createCell(new Coordinate(0, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellSku.setValue(prod.getSKU());
	        excel.createCell(sheet, cellSku);
	        // Create the asin title cell.
	        Cell cellTitle = CellFactory.getInstance().createCell(new Coordinate(1, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellTitle.setValue(prod.getTitle());
	        excel.createCell(sheet, cellTitle);
	        // Create the price title cell.
	        Cell cellACat = CellFactory.getInstance().createCell(new Coordinate(2, i),Cell.CELL_RESULT_UNKNOWN,workBook);
	        cellACat.setValue(String.valueOf(prod.getAmazonCategory()));
	        excel.createCell(sheet, cellACat);
			i++;
		}        
  
        excel.saveFile();
        System.out.println("Amazon Titles and Categories XLS Saved!");		
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
}
