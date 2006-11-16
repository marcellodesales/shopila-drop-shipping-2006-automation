package com.shopila.global.filemanager.status;

import java.util.Date;

public interface FileModificationStrategyIF {

	public boolean hasModified(String fileName, Date dayToCompare);
}
