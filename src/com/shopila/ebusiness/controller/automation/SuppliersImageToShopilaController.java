package com.shopila.ebusiness.controller.automation;

import com.shopila.ebusiness.model.supplierautomation.RepositoriesFactory;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Map;

public class SuppliersImageToShopilaController {

	private static SuppliersImageToShopilaController singleton;
	/**
	 * @uml.property  name="petraProdsInventory"
	 * @uml.associationEnd  qualifier="key:java.lang.Object java.util.Hashtable"
	 */
	private static Map<String, Hashtable> petraProdsInventory = null;
	
	private static final SuppliersImageToShopilaController sitsc = SuppliersImageToShopilaController.getInstance();

	private SuppliersImageToShopilaController() {
	}

	public static SuppliersImageToShopilaController getInstance() {
		if (singleton == null) {
			singleton = new SuppliersImageToShopilaController();
		}
		return singleton;
	}
	
	public ResultSet getProductListFromSupplier(String csvFileName, String code) throws SQLException, ClassNotFoundException{
		DatabaseLayer ys = RepositoriesFactory.getInstance().getImageListRepository();
		return ys.select("SELECT * FROM ["+csvFileName+"] WHERE code LIKE '"+code+"%'");		
	}
	
	public ResultSet getAllProductList(String csvFileName) throws SQLException, ClassNotFoundException{
		DatabaseLayer ys = RepositoriesFactory.getInstance().getImageListRepository();
		return ys.select("SELECT * FROM ["+csvFileName+"]");		
	}

	/**
	 * Error while retrieving UPCs... It comes as a big number... (xxxx.0) must remove .0
	 * @return
	 * @throws SQLException
	 * @throws ClassNotFoundException
	 */ 
	/*public Map<String, Hashtable> getPetraProductList() throws SQLException, ClassNotFoundException{
		ResultSet supplierRS = sitsc.getProductListFromSupplier("supplier-petra.csv");
					
		String manuf = "", sku = "", upc = "";
		System.out.println("Getting all petra info from repository...");
		
		Map<String, Hashtable> petraProds = new Hashtable<String, Hashtable>();				
		Hashtable<String, String> prod = null; 
	
		while (supplierRS.next()) {			
			sku   = supplierRS.getString("VENDOR SKU");
			upc   = supplierRS.getString("UPC");
			manuf = supplierRS.getString("BRAND NAME");			
			
			sku   = (sku != null)   ? sku.toUpperCase().replace(" ","").replace("-","").replace("+","").replace("(","").replace(")","").replace("/","").replace(".","").trim() : "";			
			upc   = (upc != null)   ? upc.toUpperCase().trim().replace(" ","").replace(".0","") : "";
			manuf = (manuf != null) ? manuf.toUpperCase().trim() : "";
			
			if (sku.equals("23200RE3"))
				System.out.println(upc);
			
			if ((!sku.equals("") && !upc.equals("") && !upc.equals("PENDING") && !upc.equals("NONE"))){
				prod = new Hashtable<String, String>();
				prod.put("SKU",sku);
				prod.put("UPC",upc);
				prod.put("MANUF",manuf);				 
				petraProds.put(manuf+sku,prod);
			}	
		}
		return petraProds;
	}
	
	public String getSkuUPCNameFromPetraList(String imageSKUName, String manufPrefix) throws SQLException, ClassNotFoundException{		
		String skuUPCName = "";
		if (petraProdsInventory ==null) 
			petraProdsInventory = getPetraProductList();
		else {							
			String sku = "", manuf = ""; 
			for(Hashtable prods : petraProdsInventory.values()){
				sku   = (String)prods.get("SKU");
				if (sku.contains(imageSKUName)){					
					manuf = (String)prods.get("MANUF");
					if (manuf.contains(manufPrefix)){
						skuUPCName = sku + (String)prods.get("UPC");
						break;
					} continue;					
				} continue;			
			}			
		}			
		return skuUPCName;
	}
	
	public String getSkuUPCNameFromPetraListCheckManuf(String imageSKUName, String manufacturer) throws SQLException, ClassNotFoundException{
		String skuUPCName = "";		
		if (petraProdsInventory ==null) 
			petraProdsInventory = getPetraProductList();
		else 
		if (petraProdsInventory.containsKey(imageSKUName)){			
			skuUPCName = imageSKUName + (String)(petraProdsInventory.get(imageSKUName)).get("UPC");			
		} 		
		return skuUPCName;
	}
*/
}
