package com.shopila.global.filemanager;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import com.shopila.global.filemanager.text.TextFileManager;

public class FileConverter {

	/**
	 * Singleton instance...
	 */
	private static FileConverter singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private FileConverter() {
	}

	/**
	 * @return FileConverter Returns an instance of this singleton.
	 */
	public synchronized static FileConverter getInstance() {
		if (singleton == null) {
			singleton = new FileConverter();
		}
		return singleton;
	}
	
	/**
	 * Fixes Petra file Header. 
	 */
	public void delimiterTextFiles(String filePath, String csvFileName,String oldDelimiter, String newDelimiter){
	    
		TextFileManager tfm = TextFileManager.getInstance();
		try {
			List lines = tfm.getFileLines(filePath);			
			List<String> csvFile = new Vector<String>(lines.size());
			
			for (Iterator iter = lines.iterator(); iter.hasNext();) 
				csvFile.add(((String) iter.next()).replace(oldDelimiter,newDelimiter));			
			
			tfm.saveFile(csvFileName,csvFile);
			
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }
	}
}
