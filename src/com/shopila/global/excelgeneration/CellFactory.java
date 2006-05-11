/*
 * @(#)CellFactory.java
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

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/**
 * A class that represents a factory of cells. <pre> CLASS: A class that represents a factory of cells. RESPONSIBILITIES: 1) creates a cell COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code>CellFactory.getInstance();</code>
 */
public class CellFactory {

    /**
     * singleton is the single instance of this class.
     */
    private static CellFactory singleton;

    /**
     * Creates the single instance.
     */
    private CellFactory(){
        // empty.
    }

    /**
     * @return Gets the single instance of this factory.
     */
    public static CellFactory getInstance(){
        if (singleton == null){
            singleton = new CellFactory();
        }
        return singleton;
    }

    /**
     * Create a new cell.
     * 
     * @param cellType The type of a cell. This value is defined on constants on the Cell class.
     * @param workBook The workbook to be used.
     * @return an abstract Cell based on the type. @see Cell for the types.
     */
    public Cell createCell(Coordinate coordinate, byte cellType, HSSFWorkbook workBook){
        return new Cell(coordinate, cellType, workBook);
    }
}