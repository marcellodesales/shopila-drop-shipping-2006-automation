package com.shopila.global.filemanager.zip;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public class ZipFilesManager {

	public static void createZipFile(String[] filenames, String outFilename, String zipPath){
	    // Create a buffer for reading the files
	    byte[] buf = new byte[18024];	    
	    try {
	        // Create the ZIP file
	        ZipOutputStream out = new ZipOutputStream(new FileOutputStream(outFilename));
	        // Set the compression ratio
	        out.setLevel(Deflater.DEFAULT_COMPRESSION);
	        // Compress the files
	        for (int i=0; i<filenames.length; i++) {
	            FileInputStream in = new FileInputStream(filenames[i]);
	    
	            // Add ZIP entry to output stream.
	            out.putNextEntry(new ZipEntry(filenames[i]));
	            
	            // Transfer bytes from the file to the ZIP file
	            int len;
	            while ((len = in.read(buf)) > 0) {
	                out.write(buf, 0, len);
	            }
	    
	            // Complete the entry
	            out.closeEntry();
	            in.close();
	        }
	    
	        // Complete the ZIP file
	        out.close();
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }		
	}
	static final int BUFFER = 2048;
	/**
	 * 
	 */
	public static void unzip(){
	     try {
	       System.out.println("Example of ZIP file decompression.");

	       // Specify file to decompress
	       String inFileName = "c:\\example.zip";
	       // Specify destination where file will be unzipped
	       String destinationDirectory = "c:\\temp\\";

	       File sourceZipFile = new File(inFileName);
	       File unzipDestinationDirectory = new File(destinationDirectory);

	       // Open Zip file for reading
	       ZipFile zipFile = new ZipFile(sourceZipFile, ZipFile.OPEN_READ);

	       // Create an enumeration of the entries in the zip file
	       Enumeration zipFileEntries = zipFile.entries();

	       // Process each entry
	       while (zipFileEntries.hasMoreElements()){
	         // grab a zip file entry
	         ZipEntry entry = (ZipEntry) zipFileEntries.nextElement();

	         String currentEntry = entry.getName();
	         System.out.println("Extracting: " + entry);

	         File destFile =
	           new File(unzipDestinationDirectory, currentEntry);

	         // grab file's parent directory structure
	         File destinationParent = destFile.getParentFile();

	         // create the parent directory structure if needed
	         destinationParent.mkdirs();

	         // extract file if not a directory
	         if (!entry.isDirectory())
	         {
	           BufferedInputStream is =
	             new BufferedInputStream(zipFile.getInputStream(entry));
	           int currentByte;
	           // establish buffer for writing file
	           byte data[] = new byte[BUFFER];

	           // write the current file to disk
	           FileOutputStream fos = new FileOutputStream(destFile);
	           BufferedOutputStream dest =
	           new BufferedOutputStream(fos, BUFFER);

	           // read and write until last byte is encountered
	           while ((currentByte = is.read(data, 0, BUFFER)) != -1)
	           {
	             dest.write(data, 0, currentByte);
	           }
	           dest.flush();
	           dest.close();
	           is.close();
	         }
	       }
	       zipFile.close();
	     
	     } catch (IOException ioe) {
	    	 ioe.printStackTrace();
	     }
	}			
}