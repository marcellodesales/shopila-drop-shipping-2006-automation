package com.shopila.ebusiness.model.crawler.amazon;

import java.util.Collection;
import java.util.Vector;

public class PageDownloadedPackageSynchronizer {
	
	private int numberOfPagesRead;
	private int maxPages;
	private Collection<AmazonProduct> prods;
	private static final String AMAZON_LOCAL_PAGES = "P:/amazon-lowest-prices/";
	
	public PageDownloadedPackageSynchronizer(int maxPages){
		this.prods = new Vector<AmazonProduct>();
		this.maxPages = maxPages;
	}
	
	public synchronized void produceAmazonProducts(Collection<AmazonProduct> collection, int index){
		this.prods = AmazonCrawlerActuator.copyAll(collection, prods);
		++this.numberOfPagesRead;
		
		if (this.numberOfPagesRead == this.maxPages)
			this.notifyAll();
	}
	
	public synchronized Collection<AmazonProduct> consumeLowestPricesCollection(){
		while (this.numberOfPagesRead < this.maxPages){
			System.out.println("Waiting to consume ... "+this.numberOfPagesRead );
			try {
				this.wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.numberOfPagesRead = 0;
		this.notifyAll();
		return this.prods;
	}
	
	public synchronized boolean isReady(){
		while (this.numberOfPagesRead != this.maxPages){			
			try {
				this.wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.notifyAll();
		return true;
	}
	
	public static String getAmazonLocalPlace(){
		return AMAZON_LOCAL_PAGES;
	}
	
	public static void main(String[] args) {
		
		int number = 10;
		PageDownloadedPackageSynchronizer pdps = new PageDownloadedPackageSynchronizer(number);
		for (int i = 0; i < number; i++) {
			new Thread(new AmazonCrawler(pdps,i+1)).start();				
			
		}		
		
		Collection<AmazonProduct> prods = pdps.consumeLowestPricesCollection();
		System.out.println("Total: "+prods.size());
	}
}
