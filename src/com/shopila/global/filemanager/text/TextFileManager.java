/*
 * @(#)FileManager.java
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

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.StringTokenizer;

import com.shopila.global.filemanager.jar.JarFileContentsLoader;

/**
 * A file manager. <pre> CLASS: A class that represents a file manager. It can be used to save lines into a given file. RESPONSIBILITIES: 1) Saves lines of string into a given file. COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code>FileManager.getInstance();</code>
 */
public class TextFileManager {
    /**
     * fLoader is the file loader instance.
     * 
     * @see TextFileLoader
     */
    TextFileLoader fileLoader = TextFileLoader.getInstance();

    /**
     * fWriter is the file writer instance.
     * 
     * @see TextFileWriter
     */
    TextFileWriter fileWriter = TextFileWriter.getInstance();

    /**
     * singleton is the singleton of this class.
     */
    private static TextFileManager singleton;

    /**
     * Private constructor only used by the singleton instance.
     */
    private TextFileManager()  {
        // empty.
    }

    /**
     * Method that returns a single instance of the class.
     * 
     * @return an instance of FileManager
     */
    public static synchronized TextFileManager getInstance(){
        if (singleton == null) {
            singleton = new TextFileManager();
        }
        return singleton;
    }

    /**
     * Saves lines of string into a given file.
     * 
     * @param filePath It is the relative path of the file to be saved.
     * @param lines It is the string lines to be saved on the file.
     * @throws UnsupportedEncodingException
     * @throws IOException
     */
    public synchronized void saveFile(String filePath, String[] lines) throws UnsupportedEncodingException, IOException {
        fileWriter.saveFile(filePath, lines);
    }

    /**
     * Saves the file on the specified filepath
     * 
     * @param filePath is the path to save the file.
     * @param lines is the string contents of the file.
     * @throws UnsupportedEncodingException
     * @throws IOException for saving the file.
     */
    public synchronized void saveFile(String filePath, List lines) throws UnsupportedEncodingException, IOException {
        fileWriter.saveFile(filePath, lines);
    }
    
    /**
     * Saves a StringBuffer into a file
     * @param filePath
     * @param lines
     * @throws UnsupportedEncodingException
     * @throws IOException
     */
    public synchronized void saveFile(String filePath, StringBuffer lines) throws UnsupportedEncodingException, IOException {
    	fileWriter.saveFile(filePath, lines);
    }

    /**
     * Get a list with the lines of the file.
     * 
     * @param filePath It is the relative path to save the file.
     * @return A List of strings of the lines.
     * @throws FileNotFoundException Exception caused when a file is not found.
     */
    public synchronized List<String> getFileLines(String filePath) throws FileNotFoundException{    	
        return this.fileLoader.getFileLines(filePath);
    }
    
    /**
     * @param filePath It is the relative path to save the file.
     * @param oldChar
     * @param NewChar 
     * @return A List of strings of the lines.
     * @throws FileNotFoundException Exception caused when a file is not found.
     */
    public synchronized List<String> getFileLines(String filePath, CharSequence oldChar, CharSequence newChar) throws FileNotFoundException{    	
        return this.fileLoader.getFileLines(filePath,oldChar,newChar);
    }
    
    /**
     * Add new text lines to an existing file
     * @param fileName The full path to the text file
     * @param newLines The list with the new lines. 
     * @throws FileNotFoundException
     */
    public synchronized void appendTextLinesToFile(String fileName, List<String> newLines) throws FileNotFoundException {
    	this.fileWriter.appendOnFile(fileName,newLines);
	}

    /**
     * @param jarFilePath is the path to the jar file.
     * @return the wrapper of a jar file.
     * @throws IOException
     */
    public synchronized JarFileContentsLoader getJarFileContents(String jarFilePath)
            throws IOException
    {
        return new JarFileContentsLoader(jarFilePath);
    }

    /**
     * Return a new string removing the backslashes characters.
     * 
     * @param str A string that will be verified.
     * @return a new string where the single slash is replaced by 2
     */
    public static String filterBackslashes(String str) {

        StringTokenizer tokenizer = new StringTokenizer(str, "\\");

        StringBuffer buf = new StringBuffer();
        while (tokenizer.hasMoreTokens())
        {
            buf.append(tokenizer.nextToken() + "\\\\");
        }

        String fixed = buf.toString();
        return fixed.substring(0, fixed.length() - 2);
    }

    /**
     * @param str String.
     * @return a new string where a double slash is replaced by 1
     */
    public static String filterBackBackslashes(String str) {
        StringTokenizer tokenizer = new StringTokenizer(str, "\\\\");

        StringBuffer buf = new StringBuffer();

        while (tokenizer.hasMoreTokens()) {
            buf.append(tokenizer.nextToken() + "\\");
        }

        String fixed = buf.toString();
        return fixed.substring(0, fixed.length() - 1);
    }

    /**
     * Verify if the file exists.
     * 
     * @param filePath A file path.
     * @return if the file exists
     */
    public boolean fileExists(String filePath) {
        return (new File(filePath)).exists();
    }

    /**
     * Verify if a string represents a directory.
     * 
     * @param path A string representing a path.
     * @return true if the path is a directory, false otherwise.
     */
    public boolean isPathADirectory(String path) {
        return (new File(path)).isDirectory();
    }
}