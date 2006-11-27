package com.shopila.global.filemanager.text;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class CSVFileLoader {

	private CSVFileLoader(){
		
	}
	
	public static List<HashMap<String,String>> loadCSVFile(String filePath, String delimiter) throws FileNotFoundException{
		List<HashMap<String,String>> fileLines = new LinkedList<HashMap<String,String>>(); 
		
		List<String> lines = TextFileLoader.getInstance().getFileLines(filePath);
		
		StringTokenizer tk;
		for (String line : lines) {
			
			tk = new StringTokenizer(line,delimiter);
				
			while(tk.hasMoreTokens()){
				
				
				
			}
		}
		
		return fileLines;
	}
	
}
