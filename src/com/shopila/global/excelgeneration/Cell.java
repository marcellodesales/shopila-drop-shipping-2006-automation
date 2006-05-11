/*
 * @(#)Cell.java
 *
 * (c) COPYRIGHT 2004 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPRIETARY
 * Template ID: ZBR05-STD-04-1940    Version: 01.00
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * wmj011    Jul 18, 2004   LIBff35168   Initial creation.
 * wja026    Jul 18, 2004   LIBff35168   Initial creation.
 * wpa014    Nov 17, 2004   LIBff35168   Format to Coding Motorola Standard.
 * wpa014    Feb 28, 2005   LIBff35168   This class uses an OSS. Package name: org.apache.poi.hssf.usermodel URL: www.apache.org.
 * qml002    Aug 04, 2005   LIBgg53409   Added the new constant CELL_PASSED_BUT_NEED_ACTION.
 */
package com.shopila.global.excelgeneration;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

/**
 * A class that represents a cell. <pre> CLASS: A class that represents a cell. RESPONSIBILITIES: 1) process styles COLABORATORS: N/A USAGE: It's possible to get an instance of the class as follow: <code>new Cell(Coordinate coords, byte type, HSSFWorkbook wb) </code>
 */
public class Cell {

    /**
     * Report title of the cell.
     */
    public static final byte CELL_TITLE_REPORT = 0;

    /**
     * Result Header of the cell.
     */
    public static final byte CELL_RESULT_HEADER = 1;

    /**
     * Result PASSED.
     */
    public static final byte CELL_RESULT_PASSED = 2;

    /**
     * Result FAILED.
     */
    public static final byte CELL_RESULT_FAILED = 3;

    /**
     * Result NOT CONFIGURATED.
     */
    public static final byte CELL_RESULT_NOTCONF = 4;

    /**
     * Result UNKNOW.
     */
    public static final byte CELL_RESULT_UNKNOWN = 5;

    /**
     * Result PASSED BUT NEED ACTION.
     */
    public static final byte CELL_RESULT_PASSED_BUT_NEED_ACTION = 6;

    /**
     * Coordinate represents the x and y coordinates (column, row).
     */
    private Coordinate coordinate;

    /**
     * The cell contents.
     */
    private String value;

    /**
     * Holds the cell format style.
     * 
     * @see HSSFCellStyle
     */
    private HSSFCellStyle style;

    /**
     * Represents the whole book (Excel).
     */
    private HSSFWorkbook workBook;

    /**
     * Defines the cell. It's based on the constants.
     */
    private byte type;

    /**
     * Defines the width of the cell.
     */
    private short width;

    /**
     * Creates a new Cell. Furthermore, the type must be specified using the constants provided by
     * this class. As a result, the cell will be created with the formated style for each type.
     * 
     * @param coords The coordinates of the line.
     * @param type The type of the cell.
     * @param wb Represents the whole book.
     */
    public Cell(Coordinate coords, byte type, HSSFWorkbook wb){
        this.coordinate = coords;

        this.type = type;
        this.workBook = wb;

        this.processStyle();

        this.width = -1;
    }

    /**
	 * Get the cell style.
	 * @return  the Style
	 * @uml.property  name="style"
	 */
    public HSSFCellStyle getStyle(){
        return this.style;
    }

    /**
	 * Get the cell content.
	 * @return  the value
	 * @uml.property  name="value"
	 */
    public String getValue(){
        return value;
    }

    /**
     * Get the cell coordinate.
     * 
     * @param coordinate
     */
    public void setCoordinates(Coordinate coordinate){
        this.coordinate = coordinate;
    }

    /**
     * Get the x coordinate (column).
     * 
     * @return The coordinate x.
     */
    public short getX(){
        return this.coordinate.getX();
    }

    /**
     * Get the y coordinate (row).
     * 
     * @return The coordinate y.
     */
    public short getY(){
        return this.coordinate.getY();
    }

    /**
	 * Set the cell Style.
	 * @param style  The cell style.
	 * @uml.property  name="style"
	 */
    public void setStyle(HSSFCellStyle style){
        this.style = style;
    }

    /**
	 * Set the cell content.
	 * @param value  The value of the cell.
	 * @uml.property  name="value"
	 */
    public void setValue(String value){
        this.value = value;
    }

    /**
	 * Get the constant representing the cell type.
	 * @return  type The cell's type.
	 * @uml.property  name="type"
	 */
    public byte getType(){
        return type;
    }

    /**
	 * Get the cell's width.
	 * @return  The cell's width.
	 * @uml.property  name="width"
	 */
    public short getWidth(){
        return width;
    }

    /**
	 * Set the cell's width.
	 * @param s  The cell's width.
	 * @uml.property  name="width"
	 */
    public void setWidth(short s){
        this.width = s;
    }

    /**
     * Process the style of the title.
     */
    private void processStyle(){
    	/*  this.style = workBook.createCellStyle();

        switch (this.type){
            case (CELL_RESULT_HEADER):
            case (CELL_TITLE_REPORT):
                this.style.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
                break;

            case (CELL_RESULT_PASSED):
            	this.style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
                break;

            case (CELL_RESULT_FAILED):
            	this.style.setFillForegroundColor(HSSFColor.CORAL.index);
                break;

            case (CELL_RESULT_NOTCONF):
            	this.style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
                break;

            case (CELL_RESULT_PASSED_BUT_NEED_ACTION):
            	this.style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
                break;
                
            case (CELL_RESULT_UNKNOWN):
            	this.style.setFillForegroundColor(HSSFColor.WHITE.index);
                break;
            default:
            	this.style.setFillBackgroundColor(HSSFColor.WHITE.index);
        }

        this.style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
        this.style.setFont(getNewFont());
        */
    }

    /**
     * Get the new font based on the cell type.
     * 
     * @return A new font based to the type of the cell.
     */
    private HSSFFont getNewFont(){

        HSSFFont font = workBook.createFont();

        switch (this.type){
            case CELL_TITLE_REPORT:
            case CELL_RESULT_HEADER:
                font.setFontName(HSSFFont.FONT_ARIAL);
                font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
                break;
            default:
                font.setFontName(HSSFFont.FONT_ARIAL);
                break;
        }
        return font;
    }
}