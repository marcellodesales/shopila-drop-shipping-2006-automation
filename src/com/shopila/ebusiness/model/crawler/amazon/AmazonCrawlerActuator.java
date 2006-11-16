/*
 * @(#)CrawlerAmazonLowestPrices.java
 *
 * (c) COPYRIGHT 2005 SHOPILA CORP.
 * SHOPILA CONFIDENTIAL PROPRIETARY
 * Template ID: ZUS05-STD-04-1940    Version: 00.01
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * shmj001   Sep 03, 2005   LIBff35168   Initial creation.
 */
package com.shopila.ebusiness.model.crawler.amazon;

import java.io.IOException;
import java.util.Collection;
import java.util.Vector;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.htmlparser.Node;
import org.htmlparser.NodeFilter;
import org.htmlparser.Parser;
import org.htmlparser.Tag;
import org.htmlparser.Text;
import org.htmlparser.filters.AndFilter;
import org.htmlparser.filters.HasAttributeFilter;
import org.htmlparser.filters.OrFilter;
import org.htmlparser.filters.TagNameFilter;
import org.htmlparser.lexer.PageAttribute;
import org.htmlparser.tags.CompositeTag;
import org.htmlparser.tags.ImageTag;
import org.htmlparser.tags.InputTag;
import org.htmlparser.tags.LinkTag;
import org.htmlparser.tags.TableColumn;
import org.htmlparser.tags.TableTag;
import org.htmlparser.util.NodeList;
import org.htmlparser.util.ParserException;
import org.htmlparser.util.SimpleNodeIterator;

import com.shopila.global.excelgeneration.Cell;
import com.shopila.global.excelgeneration.CellFactory;
import com.shopila.global.excelgeneration.Coordinate;
import com.shopila.global.excelgeneration.ExcelCreator;

/*
 * AmazonCrawlerActuator is used to retrieve the lowest prices
 * from the amazon web site... It uses the Amazon Product bean to 
 * handle the information of each product listed on the site.
 * An actuator is the mechanism by which an agent acts upon an 
 * environment. The agent can be either an artificial intelligent 
 * agent or any other autonomous agent.
 */
/*
 * @(#)AmazonCrawlerActuator
 * (c) COPYRIGHT 2005 SHOPILA INC.
 * SHOPILA CONFIDENTIAL PROPRIETARY
 * Template ID: ZBR05-STD-04-1940    Version: 01.00
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * shoms01   5:16:41 PM, 2005   LIBff35168   Initial creation.
 * 
 */
public class AmazonCrawlerActuator {
	
	private String webaddress;
	
	public AmazonCrawlerActuator(String webaddress){
		this.webaddress = webaddress;
	}
	/*
	 * AmazonProduct private factory to great the beans.
	 */
	private AmazonProduct amazonProductFactory(String sku, String asin, String title, float price, float lowestPrice){
		return new AmazonProduct(sku,asin,title,price,lowestPrice);
	}
	
	private String getTextOnLink(CompositeTag linkTag){
		//get the node of the link tag and get the text that's asin code
		return ((CompositeTag)(linkTag.getChild(1))).getChild(0).getText();
	}
	
	/**
	 * @return
	 */
	public Collection<AmazonProduct> parseAmazonLowestPriceProducts(){
		Parser parser = null;
		NodeList list = null;
		/*
  <td class="mivListingItemCellOn" style="text-align: left;">
    300-MBI70027
  </td>

..... and the last tr has the attribute class="...Off"

<tr >
  <td class="mivListingItemCellOff" style="text-align: left;">
    300-PLRUS268
  </td>		 
		 */
		NodeFilter prodList = new AndFilter(new TagNameFilter ("td"), 
								 new OrFilter(
										 new HasAttributeFilter("class","mivListingItemCellOff"),
										 new HasAttributeFilter ("class", "mivListingItemCellOn"))
								);                                         
		try {
			parser = new Parser(this.webaddress);
			//nodes = parser.extractAllNodesThatAre(TableTag.class);
			list = parser.extractAllNodesThatMatch(prodList);
		} catch (ParserException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		SimpleNodeIterator iter = list.elements();
		String sku = null;
		String asin = null;
		String price = null;
		String title = null;
		String lowestPrice = null;
		
		Collection<AmazonProduct> prods = new Vector<AmazonProduct>();
		
		//Last updates they put the bottom td as used in the filter
		//j is used to controll the collection.
		while(iter.hasMoreNodes()){
			iter.nextNode();			//this next was needed from oct2005
			//it will be a table column... the first one is only the value...
			CompositeTag colSku = (CompositeTag)iter.nextNode();
			sku = colSku.getChild(0).getText();      //there's a white space big when we get a td blanked
			if (sku == null || sku.length() == 0 || sku.trim().equals("")) //if there's no sku anymore
				break;
			sku = sku.trim();
			/* 
tag (52003[1144,2],52064[1144,63]): td class="mivListingItemCellOn" style="te...
  Txt (52064[1144,63],52070[1145,4]): \n    
  Tag (52070[1145,4],52150[1145,84]): a href="http://www.amazon.com/exec/obidos...
    Txt (52150[1145,84],52160[1145,94]): B000930F7G
    End (52160[1145,94],52164[1145,98]): /a
  Txt (52164[1145,98],52168[1146,2]): \n  
  End (52168[1146,2],52173[1146,7]): /td 
			 */			
			Node a = iter.nextNode();
			//get the node of the link tag and get the text that's asin code
			asin = this.getTextOnLink((CompositeTag)a);
			
			//pass the nodes not neededed...
			iter.nextNode(); 
			Node bTitle = iter.nextNode();
			
			title = this.getTextOnLink((CompositeTag)bTitle);
			
			iter.nextNode(); iter.nextNode();
			iter.nextNode();
			
			CompositeTag colPrice = (CompositeTag)iter.nextNode();
			price = ((InputTag)colPrice.getChild(3)).getAttribute("value");
			if (price.equals("")) {
				iter.nextNode();
				continue;
			}
			//avoid "1,385.99" java.lang.NumberFormatException 
			price = price.replace(',',' ').replaceAll(" ","");
			
			CompositeTag colLowestPrice = (CompositeTag)iter.nextNode();
			CompositeTag td = (CompositeTag)(colLowestPrice.getChild(1));
			//products not available anymore shows an empty td and this caused nullPointException...
			if (td == null) {	
				System.out.println("---> "+sku);
				System.out.println(asin);
				System.out.println(price+" <---");
				//There's a blank td with no information about the lowest price. Then, consider the lowest price as the shopila price 
				prods.add(this.amazonProductFactory(sku,asin,title,Float.parseFloat(price),Float.parseFloat(price)));
				
				iter.nextNode();	
				continue;
			} else 
			if (td.getChild(0) instanceof ImageTag){
				/*
				 * Link to : http://localhost/exec/obidos/tg/detail/offer-listing/-/B0002DNZSO/all/102-3297793-8829752; titled : ; begins at : 126505; ends at : 126589, AccessKey=null
				 LinkData
				 --------
				 	0 Tag (126589[2218,88],126753[2218,252]): img src="http://g-images.amazon.com/i...
				 	*** END of LinkData ***
				 */				
				lowestPrice = price;
			} else {
				/*
				 Link to : http://localhost/exec/obidos/tg/detail/offer-listing/-/B00079V9XG/all/102-3297793-8829752; titled : $559.00; begins at : 122331; ends at : 122415, AccessKey=null
				 LinkData
				 --------
				 ---->>>>> 0 Txt (122415[2148,88],122422[2148,95]): $559.00
				 *** END of LinkData ***
				 */
				lowestPrice = (td.getChild(0).getText()).substring(1);
				lowestPrice = lowestPrice.replace(',',' ').replaceAll(" ","");;
				lowestPrice = lowestPrice.equals("owPriceforcondition") ? price : lowestPrice; 
			}
			iter.nextNode();
			prods.add(this.amazonProductFactory(sku,asin,title,Float.parseFloat(price),Float.parseFloat(lowestPrice)));
		}				
		return prods;
	}
	
	/**
	 * @param from
	 * @param to
	 * @return
	 */
	public static Collection<AmazonProduct> copyAll(Collection<AmazonProduct> from, Collection<AmazonProduct> to){
		for (AmazonProduct product : from) {
			if (!to.contains(product))
				to.add(product);
		}
		return to;
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		/*Collection<AmazonProduct> prods = new Vector();
		
		CrawlerAmazonLowestPrices2 crawler = new CrawlerAmazonLowestPrices2("http://localhost/page7.htm");
		prods = copyAll(crawler.parseAmazonLowestPriceProducts(), prods);
		
		*/
		
		Collection<AmazonProduct> prods = new Vector<AmazonProduct>();
		AmazonCrawlerActuator crawler = null;
		//for (int i = 0; i < 26; i++) {
			
			crawler = new AmazonCrawlerActuator("P:\\amazon-lowest-prices\\9.htm");
			prods = copyAll(crawler.parseAmazonLowestPriceProducts(), prods);
			System.out.println("size of prods="+prods.size());
			/*try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		//}
		 	*/
	}

}
