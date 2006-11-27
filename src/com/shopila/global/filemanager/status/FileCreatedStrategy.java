package com.shopila.global.filemanager.status;

import java.io.File;
import java.util.Date;

public class FileCreatedStrategy implements FileModificationStrategyIF {

	public boolean hasModified(String fileName, Date dayToCompare) {
		return new File(fileName).exists();	
	}
}
