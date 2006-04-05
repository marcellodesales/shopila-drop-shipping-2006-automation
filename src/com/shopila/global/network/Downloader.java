package com.shopila.global.network;

import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.util.Date;
import java.util.StringTokenizer;
import java.net.URLConnection; 

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;

public class Downloader {

	/**
	 * The header index 0 returns
	 * Not Found: HTTP/1.1 404 Not Found
	 * Found:     HTTP/1.1 200 OK 
	 * @param fileURL the URL for the file.
	 * @return Whether the file on the given URL exists or not
	 */
	public static boolean fileExists(URL fileURL){
		
        try {
			return fileURL.openConnection().getHeaderField(0).indexOf("404") == -1;
        } catch (NullPointerException e) {
        	return false;
        } catch (IOException e) {
			e.printStackTrace();
			return false;
		}        		
	}
	
	private static void printlist(String names[], String title) {
		System.out.println(title);
		for (int i=0, n=names.length; i<n; i++) {
			System.out.println("\t" + names[i]);
		}
	}
	
	private void printSupportedImageFilters(){
		String readerNames[] = ImageIO.getReaderFormatNames();
		printlist(readerNames, "Reader names:");
	    String readerMimes[] = ImageIO.getReaderMIMETypes();
	    printlist(readerMimes, "Reader MIME types:");
	    String writerNames[] = ImageIO.getWriterFormatNames();
	    printlist(writerNames, "Writer names:");
	    String writerMimes[] = ImageIO.getWriterMIMETypes();
	    printlist(writerMimes, "Writer MIME types:");
	}
	
	private static String getFileName(URL url){
		
		String fileName = url.getFile();
		
		StringTokenizer token = new StringTokenizer(fileName,"/");
		System.out.println(token.countTokens());
		if (token.countTokens() == 1)
			fileName = token.nextToken();
		else 
		for (int i = 1; i <= token.countTokens(); i++) {
			token.nextElement();
		}				
		return token.nextToken();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
	    try {
	        // Create a URL for the image's location
	    	//http://www.inventorysource.com/images/noImage.jpg
	        URL url = new URL("http://www.inventorysource.com/images/dh/DH00006.jpg");	        
	    	URLConnection u = url.openConnection();
	    
	        // Display the URL address, and information about it.
	        System.out.println(u.getURL().toExternalForm() + ":");
	        System.out.println("  Name: "+getFileName(url));
	        System.out.println("  Content Type: " + u.getContentType());
	        System.out.println("  Content Length: " + u.getContentLength());
	        System.out.println("  Last Modified: " + new Date(u.getLastModified()));
	        System.out.println("  Expiration: " + u.getExpiration());
	        System.out.println("  Content Encoding: " + u.getContentEncoding());
	        
	        // Read and print out the first five lines of the URL.
	        System.out.println("First five lines:");
	                       	    
	        //ImageOutputStream 
	        
	        //System.out.println(a.getAbsoluteFile());
      
	        
	        
	        // Get the image
	        java.awt.Image image = java.awt.Toolkit.getDefaultToolkit().getDefaultToolkit().createImage(url);
	        
	        
	        
	    } catch (MalformedURLException e) {
	    	e.printStackTrace();
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }

/*		 try
		    {
			HTTPConnection con = new HTTPConnection("www.myaddr.net");
			HTTPResponse   rsp = con.Get("/my/file");
			if (rsp.getStatusCode() >= 300)
			{
			    System.err.println("Received Error: "+rsp.getReasonLine());
			    System.err.println(rsp.getText());
			}
			else{
			    File image = new File();
			}
			rsp = con.Get("/another_file");
			if (rsp.getStatusCode() >= 300)
			{
			    System.err.println("Received Error: "+rsp.getReasonLine());
			    System.err.println(rsp.getText());
			}
			else
			    other_data = rsp.getData();
		    }
		    catch (IOException ioe)
		    {
			System.err.println(ioe.toString());
		    }
		    catch (ParseException pe)
		    {
			System.err.println("Error parsing Content-Type: " + pe.toString());
		    }
		    catch (ModuleException me)
		    {
			System.err.println("Error handling request: " + me.getMessage());
		    }

*/
	}

}
