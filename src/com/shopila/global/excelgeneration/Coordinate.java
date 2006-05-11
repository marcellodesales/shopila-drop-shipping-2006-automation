/*
 * @(#)Coordinate.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           Jul 18, 2004      LIBff35168          Initial creation
 * wja026           Jul 18, 2004      LIBff35168          Initial creation
 * wpa014           Nov 17, 2004      LIBff35168          Format to Coding Motorola Standard
 */
package com.shopila.global.excelgeneration;

/**
 * A class that represents a coordinate. <pre> CLASS: A class that represents a coordinate (x,y). RESPONSIBILITIES: 1) Creates a coordinate. 2) Get the x and y coordinates. COLABORATORS: N/A USAGE: It's possible to get an instance of the class as follow: <code>new Coordinate(int x, int y) </code>
 */
public class Coordinate {

    /**
     * x is the column count.
     */
    private short x;

    /**
     * y is the row count.
     */
    private short y;

    /**
     * Creates a new Coordinate. Used to avoid casting int to float values to the XLS creator.
     * 
     * @param x The column counter.
     * @param y The row counter.
     */
    public Coordinate(int x, int y){
        this.x = (short) x;
        this.y = (short) y;
    }

    /**
	 * Get the x value.
	 * @return  the column counter.
	 * @uml.property  name="x"
	 */
    public short getX(){
        return x;
    }

    /**
	 * Get the y value.
	 * @return  the row counter.
	 * @uml.property  name="y"
	 */
    public short getY(){
        return y;
    }
}