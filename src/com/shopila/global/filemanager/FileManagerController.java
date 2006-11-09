package com.shopila.global.filemanager;

import com.shopila.ebusiness.model.marketplaceautomation.GenerateUploadFiles.ShopilaFeeds;
import com.shopila.global.excelgeneration.ExcelToCSVConverter;
import com.shopila.global.filemanager.text.TextFileManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

public class FileManagerController {
	
	private static FileManagerController singleton;

	private FileManagerController() {

	}

	public static FileManagerController getInstance() {
		if (singleton == null) {
			singleton = new FileManagerController();
		}
		return singleton;
	}
	
	public boolean createDirectory(File filePath){
		return filePath.mkdir();
	}
	
	public boolean createDirectory(String filePath){
		File dir = new File(filePath);
		return dir.mkdir();
	}
	
	public boolean copyFile(File fileToMove, File newFileName) throws FileNotFoundException,IOException{		
	     FileChannel in = null, out = null;
	     if (!fileToMove.exists())
	    	 throw new FileNotFoundException(fileToMove.getAbsolutePath()+": (The system cannot find the file specified)");	     
	     else 
		     try {          
		    	 in = new FileInputStream(fileToMove).getChannel();
			     out = new FileOutputStream(newFileName).getChannel();
			     in.transferTo( 0, in.size(), out);
	 
			} finally {
					try {
						if (in != null)
							in.close();
				        if (out != null)     
				        	out.close();					
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	    	  }
	    	  return true;	    	
	}
	
	public boolean moveFile(File fileToMove, File newDir){
		return fileToMove.renameTo(newDir);
	}
	
	/**
	 * @param dirPath
	 * @param filter
	 * @return
	 */
	public Map<String,File> getFileListFromDirectory(String dirPath, FilenameFilter filter){
		File dir = new File(dirPath);		 	    
	    File[] children = dir.listFiles(filter);
	    Map<String,File> list = null;
	    if (children == null) {
	        // Either dir does not exist or is not a directory
	    } else {
	    	list = new Hashtable<String, File>(children.length);
	    	for (File child : children) {
	            list.put(child.getName(),child);                         				
			}
	    }
	    return list; 
	}
	
	/**
	 * @param dir is the directory visited
	 * @param fileTypeWithoutDot is the file type without the (".") e.g.: .jpg
	 * @return An array of the strings of the files, filtered to the extention type.
	 * If it's null represents nothing...
	 * TODO See what happens here in null cases... 
	 */
	public File[] getFileList(File dir, FilenameFilter filter){	    
	    File[] children = dir.listFiles(filter);
		return children; 
	}
	
	public void convertTabToCSVDelimited(String tabFilePath, String newCsvFilePath){
		FileConverter.getInstance().delimiterTextFiles(tabFilePath,newCsvFilePath,"\t",",");
	}
	
	public void convertXLStoCSVDelimited(String xlsFilePath, String newCsvFilePath) throws UnsupportedEncodingException, IOException{
		
		ExcelToCSVConverter.getInstance().convert(xlsFilePath,newCsvFilePath,",");
	}
	
	public void saveFile(String filePath, List lines) throws UnsupportedEncodingException, IOException{
		TextFileManager.getInstance().saveFile(filePath,lines);
	}
	
	public void saveFile(String filePath, StringBuffer lines) throws UnsupportedEncodingException, IOException{
		TextFileManager.getInstance().saveFile(filePath,lines);
	}

	public void setFileReadableOnly(String filePath){
		new File(filePath).setReadOnly();		
	}
	
	public static byte[] getBytesFromFile(File file) throws IOException {
        InputStream is = new FileInputStream(file);
    
        // Get the size of the file
        long length = file.length();
    
        // You cannot create an array using a long type.
        // It needs to be an int type.
        // Before converting to an int type, check
        // to ensure that file is not larger than Integer.MAX_VALUE.
        if (length > Integer.MAX_VALUE) {
            // File is too large
        }
    
        // Create the byte array to hold the data
        byte[] bytes = new byte[(int)length];
    
        // Read in the bytes
        int offset = 0;
        int numRead = 0;
        while (offset < bytes.length
               && (numRead=is.read(bytes, offset, bytes.length-offset)) >= 0) {
            offset += numRead;
        }
    
        // Ensure all the bytes have been read in
        if (offset < bytes.length) {
            throw new IOException("Could not completely read file "+file.getName());
        }
    
        // Close the input stream and return bytes
        is.close();
        return bytes;
    }
}
