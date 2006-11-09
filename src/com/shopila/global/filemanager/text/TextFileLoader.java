/*
 * @(#)FileLoader.java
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
 */
package com.shopila.global.filemanager.text;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/**
 * A class that represents a file loader. <pre> CLASS: A class that represents a file loader used to read lines of the file, read  configuration file.  RESPONSIBILITIES: 1) Get file lines inside a package. 2) Read the lines of the file. 3) Read the configuration file COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code>FileLoader.getInstance();</code>
 */
public class TextFileLoader {

    /**
     * filePath is the relative path of the file.
     */
    private String filePath;

    /**
     * file is the reader of the file.
     */
    private FileReader file;

    /**
     * readerOfFile is the output
     */
    private BufferedReader readerOfFile;

    /**
     * singleton the single instance of this class.
     */
    private static TextFileLoader singleton;

    /**
     * Private constructor only used by the singleton instance.
     */
    private TextFileLoader() {
        // empty
    }

    /**
     * Method that returns a single instance of the class
     * 
     * @return An instance of this file loader.
     */
    public static synchronized TextFileLoader getInstance() {
        if (singleton == null) {
            singleton = new TextFileLoader();
        }
        return singleton;
    }

    /**
     * Read the lines of the file.
     * 
     * @param filePath The full path of the file - C:\file.txt
     * @return a List of String with the lines.
     * @throws FileNotFoundException Exception caused when a file is not found.
     */
    public synchronized List<String> getFileLines(String filePath) throws FileNotFoundException {
        this.filePath = filePath;

        List<String> fileLines = new LinkedList<String>();

        try {
            file = new FileReader(this.filePath);
            readerOfFile = new BufferedReader(file);
            fileLines = this.getTextFileLines(readerOfFile);
        } catch (IOException ioe) {
            System.err.println(ioe.getMessage());
        } finally {
            try {
                readerOfFile.close();
                file.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return fileLines;
    }
    
    public synchronized List<String> getFileLines(String filePath, CharSequence oldChar, CharSequence newChar) throws FileNotFoundException {
        this.filePath = filePath;

        List<String> fileLines = new LinkedList<String>();

        try {
            file = new FileReader(this.filePath);
            readerOfFile = new BufferedReader(file);
            fileLines = this.getTextFileLines(readerOfFile, oldChar, newChar);
        } catch (IOException ioe) {
            System.err.println(ioe.getMessage());
        } finally {
            try {
                readerOfFile.close();
                file.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return fileLines;
    }

    /**
     * Reads the configuration file
     * 
     * @param reader A character output stream.
     * @return The List of lines of the given file.
     * @throws IOException
     */
    private List<String> getTextFileLines(BufferedReader reader) throws IOException {
        String line = new String();
        List<String> fileLines = new LinkedList<String>();

        while ((line = reader.readLine()) != null) {
            fileLines.add(line);
        }
        return fileLines;
    }
    
    private List<String> getTextFileLines(BufferedReader reader, CharSequence oldChar, CharSequence newChar) throws IOException {
        String line = new String();
        List<String> fileLines = new LinkedList<String>();
        
        while ((line = reader.readLine()) != null) {
        	line = line.replace(oldChar,newChar);
            fileLines.add(line);
        }
        return fileLines;
    }

    /**
     * Method used to get file lines inside a package.
     * 
     * @param filePath The file's path.
     * @return Gets all lines from a file inside a jar file.
     * @throws IOException An I/O exception.
     */
    public List getFileLinesInsidePackage(String filePath) throws IOException {
        return this.getTextFileLines(new BufferedReader(new FileReader(new File(filePath))));
    }
}