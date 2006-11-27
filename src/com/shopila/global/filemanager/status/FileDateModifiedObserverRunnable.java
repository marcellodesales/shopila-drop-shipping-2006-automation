package com.shopila.global.filemanager.status;

import java.text.SimpleDateFormat;
import java.util.Date;

public class FileDateModifiedObserverRunnable implements Runnable {

	private String fileName;
	private Date dayToCompare;
	private FileModificationStrategyIF strategy;
	
	/**
	 * Observes if the file changed using a specified date and the strategy.
	 * @param fileName
	 */
	public FileDateModifiedObserverRunnable(String fileName, Date day, FileModificationStrategyIF strategy){
		this.fileName = fileName;
		this.dayToCompare = day;
		this.strategy = strategy;
	}	
	
	/**
	 * Observes if the file changed in today using a strategy.
	 * @param fileName
	 * @param strategy
	 */
	public FileDateModifiedObserverRunnable(String fileName, FileModificationStrategyIF strategy){
		this(fileName,new Date(),strategy);
	}
	
	public void run() {
		try {
			System.out.println("Observing "+this.fileName+" to be changed to the date "+new SimpleDateFormat("MM/dd/yyyy").format(this.dayToCompare));
			
//			do {
//				Thread.sleep(2000);																
//			} while(!this.strategy.hasModified(this.fileName,this.dayToCompare));
			
			for (; !this.strategy.hasModified(this.fileName,this.dayToCompare); ){
				Thread.sleep(2000);
			}
			
			System.out.println("File "+this.fileName+" has changed to the expected date...");			
			
		} catch (Exception e) {
		}			
	}
}