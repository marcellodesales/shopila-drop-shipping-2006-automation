package com.shopila.global.filemanager.status;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateLastChangeModifiedStrategy implements FileModificationStrategyIF {

	public boolean hasModified(String fileName, Date dayToCompare) {
		File lastLowestPrice = new File(fileName);						
		String fileDate = "", todayDate = "";
		todayDate = new SimpleDateFormat("yyyyMMdd").format(dayToCompare);			
		fileDate = new SimpleDateFormat("yyyyMMdd").format(new Date(lastLowestPrice.lastModified()));												
		return fileDate.equals(todayDate);
	}
}
