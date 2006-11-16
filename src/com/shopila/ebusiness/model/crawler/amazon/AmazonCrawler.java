package com.shopila.ebusiness.model.crawler.amazon;

import java.util.Collection;

public class AmazonCrawler implements Runnable {

	private PageDownloadedPackageSynchronizer pds;
	private int index;
	
	
	public AmazonCrawler(PageDownloadedPackageSynchronizer pds, int index){
		this.pds = pds;
		this.index = index;
		
	}
	
	public void run() {	
		System.out.println("-> Shopila Crawlers at "+PageDownloadedPackageSynchronizer.getAmazonLocalPlace()+"ShopilaPage-"+(this.index)+".html");

		AmazonCrawlerActuator  crawler = new AmazonCrawlerActuator(PageDownloadedPackageSynchronizer.getAmazonLocalPlace()+"ShopilaPage-"+(this.index)+".html");
		Collection<AmazonProduct> prods = crawler.parseAmazonLowestPriceProducts(); 
		this.pds.produceAmazonProducts(prods,this.index);
		
		System.out.println("Shopila's Amazon Web Crawler retrived "+prods.size()+" products from index "+this.index);
	}

}
