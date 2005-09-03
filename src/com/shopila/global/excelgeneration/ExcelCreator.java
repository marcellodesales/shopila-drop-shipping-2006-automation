/*
 * @(#)ExcelCreator.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           18/07/2004      LIBff35168          Initial creation
 * wja026           18/07/2004      LIBff35168          Initial creation
 * wpa014           17/11/2004      LIBff35168          Format to Coding Motorola Standard
 * wpa014           28/02/2005      LIBff35168          This class uses an OSS. Package name: org.apache.poi.hssf.usermodel URL: www.apache.org 
 */
package com.shopila.global.excelgeneration;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/**
 * A class that creates an Excel file.
 * 
 * <pre>
 * 
 *  CLASS:
 *  A class that creates an Excel file.
 * 
 *  RESPONSIBILITIES:
 *  1) Create Sheet
 *  2) Create cell
 * 
 *  COLABORATORS:
 *  N/A
 * 
 *  USAGE:
 *  It's possible to get an instance of the class as follow:
 *  
 * <code>
 * new ExcelCreator(String fileNamePath, HSSFWorkbook workBook) 
 * </code>
 *  
 *  @see HSSFWorkbook
 */
public class ExcelCreator {

    /**
     * workbook is the work book that represents the whole .xls file.
     */
    private HSSFWorkbook workBook;

    /**
     * fileOut is the output stream of the file to be used.
     */
    private FileOutputStream fileOut;

    /**
     * fileNamePath is the relative .xls file name path to be used to create the new file.
     */
    private String fileNamePath;

    /**
     * Creates an XLS file based on a log file and a given workbook.
     * 
     * @param fileNamePath is the relative path to where a .xls file will be created.
     * @param workBook is the default workbook to be used to create a new .xls file.
     * @throws FileNotFoundException if the file could not be saved.
     */
    public ExcelCreator(String fileNamePath, HSSFWorkbook workBook) throws FileNotFoundException {
        this.fileNamePath = fileNamePath;
        this.workBook = workBook;
    }

    /**
     * Saves the file on the fileName, that also describes the path of the file.
     * 
     * @throws FileNotFoundException if the file could not be saved.
     * @throws IOException if an error occur while saving the file.
     */
    public void saveFile() throws FileNotFoundException, IOException {
        fileOut = new FileOutputStream(fileNamePath);
        workBook.write(fileOut);
        fileOut.close();
    }

    /**
     * Create a new Excel sheet.
     * 
     * @param sheetTitle The title of the sheet.
     * @return A new sheet of the excel file.
     */
    public HSSFSheet createSheet(String sheetTitle){
        return workBook.createSheet(sheetTitle);
    }

    /**
     * Create a cell.
     * 
     * @param sheet A given sheet
     * @param cell The representation of a cell.
     * @return A formated cell. 12/06/2004 21:59:59
     */
    public HSSFCell createCell(HSSFSheet sheet, Cell cell){
        // Create a cell and put a value in it.
        HSSFCell excel = sheet.createRow(cell.getY()).createCell(cell.getX());

        excel.setCellValue(cell.getValue());

        if (cell.getStyle() != null){
            excel.setCellStyle(cell.getStyle());
        }

        return excel;
    }

    /**
     * Method main.
     * 
     * @param args An array of arguments
     */
    public static void main(String[] args){
        try {
            // Create a Excel Workbook.
            HSSFWorkbook workBook = new HSSFWorkbook();

            // Create an Excel file.
            ExcelCreator excel = new ExcelCreator("C:/tafTests.xls", workBook);

            // Create an Excel sheet.
            HSSFSheet sheet = excel.createSheet("TAF Plus Tests");

            // Create a new cell.
            Cell cell = CellFactory.getInstance().createCell(new Coordinate(0, 2),Cell.CELL_RESULT_HEADER,excel.workBook);

            cell.setValue("New Value");

            excel.createCell(sheet, cell);

            excel.saveFile();

            System.out.println("Saved!");

        }
        catch (FileNotFoundException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (IOException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}