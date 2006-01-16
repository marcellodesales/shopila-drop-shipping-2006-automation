package com.shopila.global.filemanager;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.Hashtable;
import java.util.Map;

public class DirectoryFileLoader {

	private static DirectoryFileLoader singleton;
	
	private DirectoryFileLoader(){
		
	}
	
	public static DirectoryFileLoader getInstance(){
		if (singleton == null){
			singleton = new DirectoryFileLoader();
		}
		return singleton;
	}
	
	public FilenameFilter getDefaultImageFilter(final String fileType){
		return new FilenameFilter() {
	        public boolean accept(File dir, String name) {
	            return !name.startsWith("."+fileType) && !name.endsWith(".db")
	            	 && (name.endsWith(fileType.toUpperCase()) || name.endsWith(fileType.toLowerCase()));
	        }
		};
	}
	
	/**
	 * @param dirPath
	 * @param fileExtension
	 * @param inLowerCase
	 * @return
	 */
	

}
