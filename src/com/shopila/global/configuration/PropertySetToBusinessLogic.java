package com.shopila.global.configuration;

import com.shopila.global.dbconnectivity.DatabaseLayer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class PropertySetToBusinessLogic {

	/**
	 * @uml.property  name="set"
	 * @uml.associationEnd  qualifier="key:java.lang.Object java.lang.String"
	 */
	private Map<String,String> set;
	private ResourceManager rm;
	private String[] keys;
	
	public PropertySetToBusinessLogic(ResourceManager rm, String[] keys){
		this.set = new HashMap<String,String>();
		this.rm = rm;
		this.keys = keys;
		this.loadKeys();
	}
	
	private void loadKeys(){
		for (int i = 0; i < this.keys.length; i++){
			this.keys[i] = this.keys[i].replace('#',(i+"").charAt(0)); 
			this.set.put(this.keys[i],this.rm.getProperty(this.keys[i]));
		}
	}
	
	/**
	 * @return  Returns the keys.
	 * @uml.property  name="keys"
	 */
	public String[] getKeys(){
		return this.keys;
	}
	
	public Collection<String> getValues(){
		return this.set.values();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] keys = {
				"supplier.0.name",
				"supplier.0.src",
				"supplier.0.url",
				"supplier.0.driver",
				"supplier.0.usr",
				"supplier.0.pwd",
				"supplier.0.sql"
		};
		PropertySetToBusinessLogic ps = new PropertySetToBusinessLogic(ResourceManager.getInstance(),keys);
	}
}
