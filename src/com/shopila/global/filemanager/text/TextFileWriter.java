/*
 * @(#)FileWriter.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           Jul 18, 2004      LIBff35168          Initial creation
 * wja026           18/07/2004      LIBff35168          Initial creation
 * wpa014           17/11/2004      LIBff35168          Format to Coding Motorola Standard
 * wes059           04/01/2005      LIBff35168          Remove import statement that is never used
 */
package com.shopila.global.filemanager.text;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.imageio.spi.ImageOutputStreamSpi;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.ImageOutputStreamImpl;

/**
 * A file writer <pre> CLASS: A file writer that is used in order to save files given an specified path.  RESPONSIBILITIES: 1) Save a file. COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code>FileWriter.getInstance();</code>
 */
public class TextFileWriter {

    /**
     * singleton is the singleton instance of this class.
     */
    private static TextFileWriter singleton;

    /**
     * Method that returns a single instance of the class.
     * 
     * @return an instance of the Singleton FileWriter.
     */
    public static synchronized TextFileWriter getInstance() {
        if (singleton == null) {
            singleton = new TextFileWriter();
        }
        return singleton;
    }

    /**
     * Saves the file specified on file path with all lines reflecting the array of strings.
     * 
     * @param filePath is the relative file path. "c:/file.txt"
     * @param lines is the lines of the file to be created.
     * @throws UnsupportedEncodingException
     * @throws IOException
     */
    public void saveFile(String filePath, String[] lines) throws UnsupportedEncodingException,
            IOException {  	
    	 
    	 FileOutputStream fileOut = new FileOutputStream(filePath);
    	 OutputStreamWriter outWriter = new OutputStreamWriter(fileOut); // throws exception
    	 PrintWriter out = new PrintWriter(outWriter);

		for (int i = 0; i < lines.length; i++) {
		    out.println(lines[i]);
		}
		
		out.close();
		outWriter.close();
    }
    
    /**
     * Saves the stringbuffer in a text file with the UTF-8/ASCII format
     * @param filePath where the file will be saved
     * @param lines the lines formated using TAB=\t and NewLineFeed=\n
     * @throws UnsupportedEncodingException
     * @throws IOException
     */
    public void saveFile(String filePath, StringBuffer lines) throws UnsupportedEncodingException, IOException {  	
 
		 FileOutputStream fileOut = new FileOutputStream(filePath);
		 OutputStreamWriter outWriter = new OutputStreamWriter(fileOut); // throws exception
		 PrintWriter out = new PrintWriter(outWriter);
		
	    out.println(lines.toString());
		
		out.close();
		outWriter.close();
    }    
    
    /**
     * Save the file.
     * 
     * @param filePath The path of the file.
     * @param lines A list of lines.
     * @throws UnsupportedEncodingException
     * @throws IOException
     */
    public void saveFile(String filePath, List lines) throws UnsupportedEncodingException, IOException  {
        String[] arrayLines = this.fromListToStringArray(lines);
       
        saveFile(filePath, arrayLines);
    }
    
    private String[] fromListToStringArray(List lines){
    	  String[] arrayLines = new String[lines.size()];

          for (int i = 0; i < lines.size(); i++) {
              arrayLines[i] = (String) lines.get(i);
          }
          return arrayLines;
    }
    
    public void appendOnFile(String fileName, List<String> newLines) throws FileNotFoundException{
    	File textFile = new File(fileName);
    	if (!textFile.exists()) 
    		throw new FileNotFoundException("The file specified does not exist!");
    	else {    
    		BufferedWriter bw = null;
    		try {
    			bw = new BufferedWriter(new FileWriter(fileName, true));
    			
    			for (Iterator<String> iter = newLines.iterator(); iter.hasNext();) {
					bw.write("\n"+iter.next());					
				}    			
	    	    
	    	    bw.newLine();
	    	    bw.flush();
    		} catch (IOException ioe) {
    			ioe.printStackTrace();
    		} finally {                       // always close the file
    			if (bw != null) try {
    				bw.close();
    			} catch (IOException ioe2) {
    				// just ignore it
    			}
    		} // end try/catch/finally    		    		
    	}
    }

    /**
     * Private constructor only used by the singleton instance.
     */
    private TextFileWriter() {
        // empty.
    }
    
    public static void main(String[] args) {
    	List<String> lines = new Vector<String>();
    	lines.add("\n\nMarcello\tHi with tab!\tanother one..");
		try {
			TextFileWriter.getInstance().appendOnFile("C:/2222.txt",lines);
			lines.add("\nNow with the secod...\tHi with tab!\tanother one..");
			lines.add("\nMore info now! It's going to be repeated!");
			TextFileWriter.getInstance().appendOnFile("C:/2222.txt",lines);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}