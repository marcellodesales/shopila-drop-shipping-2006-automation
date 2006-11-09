package com.shopila.global.filemanager.image;

import com.shopila.global.network.Downloader;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.StringTokenizer;
import javax.imageio.ImageIO;

public class ImageWriter {
	
	private String imageRepositoryDirPath;

	/**
	 * Singleton instance...
	 */
	private static ImageWriter singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private ImageWriter(String imageRepository) {
		this.imageRepositoryDirPath = imageRepository;
	}

	/**
	 * @return ImageWriter Returns an instance of this singleton.
	 */
	public synchronized static ImageWriter getInstance(String imageRepository) {
		if (singleton == null) {
			singleton = new ImageWriter(imageRepository);
		}
		return singleton;
	}
	
	public static void showURLInfo(URLConnection u){
        // Display the URL address, and information about it.
        System.out.println(u.getURL().toExternalForm() + ":");
        System.out.println("  Content Type: " + u.getContentType());
        System.out.println("  Content Length: " + u.getContentLength());
        System.out.println("  Last Modified: " + new Date(u.getLastModified()));
        System.out.println("  Expiration: " + u.getExpiration());
        System.out.println("  Content Encoding: " + u.getContentEncoding());		
	}
	
	/**
	 * Saves an image from the URL
	 * @param imageURL is the URL to the image to be saved.
	 * @throws IOException
	 */
	public boolean saveImageFromURL(String imageURL, String newName) throws IOException{
		if (!Downloader.fileExists(new URL(imageURL)))
			return false;
		else {
			URL url = new URL(imageURL);
	        BufferedImage bb = ImageIO.read(this.getImageInputStream(url)); 
	        this.saveImagePath(bb,new File(new File(this.imageRepositoryDirPath),newName));
	        return true;
		}
	}
	
	/**
	 * @param url is a valid Internet URL
	 * @return an InputStream of the image of the URL
	 * @throws IOException
	 */
	private InputStream getImageInputStream(URL url) throws IOException{
    	URLConnection u = url.openConnection();    
    	return u.getInputStream();	        		
	}
	
	/**
	 * @param bi is the bufferedImage from the InputStream
	 * @param imageToSave is the full path name of the file
	 * @throws IOException if an error occur while saving the image. (Permission to the directory...)
	 */
	private void saveImagePath(BufferedImage bi, File imageToSave) throws IOException{
		ImageIO.write(bi,"jpg",imageToSave);
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		try {			
			//ImageWriter.showURLInfo(conn);

			URLConnection conn = (new URL("http://www.shopila.com/images/VCH-250.jpg")).openConnection();
            System.out.println(conn.getHeaderField(0));                        
            System.out.println((conn.getHeaderField(0).indexOf("404") == -1 ? "Found" : "Not found"));
            
            URLConnection conn2 = (new URL("http://www.shopila.com/images/1-52nh.jpg")).openConnection();
            System.out.println(conn2.getHeaderField(0));                        
            System.out.println((conn2.getHeaderField(0).indexOf("404") == -1 ? "Found" : "Not found"));
            
			
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
