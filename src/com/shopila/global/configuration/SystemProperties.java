/*
 * @(#)SystemProperties.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           18/07/2004      LIBff35168          Initial creation
 * wja026           18/07/2004      LIBff35168          Initial creation
 * wpa014           17/11/2004      LIBff35168          Format to Coding Motorola Standard
 * wes059           04/01/2005      LIBff35168          Remove import statement that is never used 
 */
package com.shopila.global.configuration;

import com.shopila.ebusiness.bindings.repositories.Repositories;
import com.shopila.ebusiness.bindings.repositories.ShopilaRepository;
import com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier;
import com.shopila.ebusiness.bindings.suppliers.Suppliers;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;
import java.util.Set;

/**
 * A class that represents the properties of the system <pre> CLASS: A class that represents the properties of the system RESPONSIBILITIES: 1) Set system properties for the whole application. 2) Get the execution instruction. 3) Print system properties. COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code>SystemProperties.getInstance();</code>
 */
public class SystemProperties {

    /**
     * singleton is the single instance of this class.
     */
    private static SystemProperties singleton;

    /**
     * A resource manager
     */
    private ResourceManager rm = ResourceManager.getInstance();

    /**
     * Private constructor only used by the singleton instance.
                                      */
    private SystemProperties() {
        //this.setSystemProperties();
    }

    /**
     * Method that returns a single instance of the class
     * 
     * @return The single instance.
     */
    public synchronized static SystemProperties getInstance() {
        if (singleton == null) {
            singleton = new SystemProperties();
        }
        return singleton;
    }

    /**
     * Print system properties
     */
    private void printSystemProperties() {
        // Get the system properties
        Properties pr = System.getProperties();
        Set allKeys = pr.keySet(); // turn keys into a set
        // Turn the Set into an array of Strings
        String[] keys = (String[])allKeys.toArray(new String[allKeys.size()]);
        // Sort the array
        Arrays.sort(keys);
        for (int i = 0; i < keys.length; i++) {
            // Print each key and its value
            System.out.println("["+i + "] = [" + keys[i] + "] = " + pr.get(keys[i]));
        }
    }
    
	/**
	 * @param repositoryName
	 * @return an instance of a DatabaseLayer for a given Shopila Repository
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
    public DatabaseLayer getShopilaRepositoryDatabaseLayer(String repositoryName) throws ClassNotFoundException, SQLException{

		Repositories rs = this.rm.getRepositories();
		DatabaseLayer dl = null;		
		
		for(ShopilaRepository sr: rs.getShopilaRepository()){
			if (sr.getName().equalsIgnoreCase(repositoryName)){
				dl = DatabaseLayer.getNewInstance(sr.getUrl(),sr.getDriver(),sr.getUsr(),sr.getPwd());
				break;
			}
		}
		return dl;
	}
    
	/**
	 * @param repositoryName
	 * @return an instance of a DatabaseLayer for a given Shopila Supplier
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public DatabaseLayer getSupplierRepositoryDatabaseLayer(String supplierName) throws ClassNotFoundException, SQLException{
		
		Suppliers s = this.rm.getSuppliers();
		DatabaseLayer dl = null;
		
		for(ShopilaSupplier ss: s.getShopilaSupplier()){
			if (ss.getName().equals(supplierName)){
				dl = DatabaseLayer.getNewInstance(ss.getRepository().getUrl(),ss.getRepository().getDriver(),ss.getRepository().getUser(),ss.getRepository().getPassword());
				//dl = DatabaseLayer.getNewInstance(ss.getRepository().getSrc(),ss.getRepository().getDriver());
				break;
			}
		}
		return dl;
	}
	
	public Suppliers getSuppliers(){
		return this.rm.getSuppliers();
	}
	
    public static void main(String[] args) {
    	SystemProperties.getInstance().printSystemProperties();
	}
}