/*
 * @(#)ResourceManager.java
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
 * wes059           28/02/2005      LIBff35168          Move tafplus.properties to resource folder
 * wps052           25/04/2005      LIBff94196          Add attribute MAPPING_FILE and method getMappingFilePath().
 * wps052           25/04/2005      LIBff94196          LX006183: Re-work after inspection.
 * qml002           Jun 14, 2005    LIBgg29839          Change JavaDoc.
 */
package com.shopila.global.configuration;
        
import com.shopila.ebusiness.bindings.repositories.Repositories;
import com.shopila.ebusiness.bindings.suppliers.Suppliers;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import org.exolab.castor.xml.MarshalException;
import org.exolab.castor.xml.ValidationException;

/**
 * A class that represents a resource manager. <pre> CLASS: A class that represents a resource manager. RESPONSIBILITIES: 1) Saves the configuration properties file. 2) Get the property. COLABORATORS: N/A USAGE: As we use the singleton pattern, we can get an instance of the class as follow: <code> ResourceManager.getInstance(); </code>
 */
public class ResourceManager {

    /**
     * The configuration PATH.
     */
    private final String CONFIG_PATH = "config";

    /**
     * The path of the configuration file properties.
     */
    private final String CONFIG_FILE = CONFIG_PATH + "/" + "shopilaautomation.properties";

    /**
     * The path for the persistence mapping file.
     */
    private final String SUPPLIERS_XML = CONFIG_PATH + "/" + "suppliers.xml";

    /**
     * The path for the persistence mapping file.
     */
    private final String REPOSITORIES_XML = CONFIG_PATH + "/" + "repositories.xml";

    /**
     * Properties of the main configuration of the application.
     */
    private Properties properties;

    /**
     * Singleton is the single instance of this class.
     */
    private static ResourceManager singleton = null;

    /**
     * Private constructor only used by the singleton instance.
     */
    private ResourceManager(){
    }

    /**
     * Get an instance of the ResourceManager. It's the main access point to this class.
     * 
     * @return ResourceManager singleton of this class.
     */
    public static synchronized ResourceManager getInstance() {
        if (singleton == null) {
            singleton = new ResourceManager();
        }
        return singleton;
    }

    /**
     * Get an application property value giving a key.
     * 
     * @param key A given key used on the application.
     * @return the property based on the key representation that the given properties given on the
     * configuration is base.
     */
    public String getProperty(String key) {
        return this.properties.getProperty(key);
    }

    /**
	 * Get the application properties.
	 * @return  The properties of the application.
	 * @see  Properties
	 * @uml.property  name="properties"
	 */
    public Properties getProperties() {
        return this.properties;
    }

    /**
     * Sets an application property value giving its key.
     * 
     * @param key The property to be changed.
     * @param value The new property.
     */
    public void setProperty(String key, String value) {
    	this.properties.setProperty(key, value);
    }

    /**
     * Get the URL resource.
     * 
     * @param resourcePath String with the path to URL resource.
     * @return The resource like image, file, etc with the default class loader.
     */
    public URL getResource(String resourcePath){
        return this.getDefaultClassLoader().getResource(resourcePath);
    }

    /**
     * Get the default class loader.
     * @return The default ClassLoader for auto contained resources.
     */
    public ClassLoader getDefaultClassLoader(){
        return ResourceAnchor.class.getClassLoader();
    }

    /**
     * Saves the application properties.
     * 
     * @param newValues A hash table with the application properties.
     * @throws IOException
     */
    public void saveProperties(Hashtable<String,String> newValues) throws IOException {

        // Get all keys from hashtable.
        Enumeration<String> en = newValues.keys();
        while (en.hasMoreElements()) {
            // For each key from the hashtable.
            String key = (String) en.nextElement();
            // Set a property with (key,value) tuple.
            this.properties.setProperty(key, (String) newValues.get(key));
        }
    }
    
    /**
     * @created Oct 2, 2005 10:17:55 PM
     * @return the suppliers from shopila
     */
    public Suppliers getSuppliers(){
        Suppliers su = null;
        try {
            su = Suppliers.unmarshal(new FileReader(SUPPLIERS_XML));            
        } catch (MarshalException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ValidationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException ioe){
            ioe.printStackTrace();
        } 
        return su;
    }
    
    /**
     * @created Oct 2, 2005 10:17:37 PM
     * @return the repositories of Shopila
     */
    public Repositories getRepositories(){
        Repositories res = null;
        try {
            res = Repositories.unmarshal(new FileReader(REPOSITORIES_XML));
        } catch (MarshalException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ValidationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException ioe){
            ioe.printStackTrace();
        } 
        return res;    
    }
    
    public static void main(String[] args) {
    	Suppliers su = getInstance().getSuppliers();
    	Repositories res = getInstance().getRepositories();
    	System.out.println(su.getShopilaSupplierCount());
    	System.out.println(res.getShopilaRepositoryCount());
    }
   
    /**
     * Verify if the configuration directory is available. Create it, if not available.
     * 
     * @return true If directory exists, false otherwise.
     
    public boolean verifyConfigFile() {
        // Verify if the config file is available
       // File file = new File(this.getShopilaRootPath() + "\\" + CONFIG_PATH);
        //return (file.exists() && file.isDirectory()) ? true : file.mkdir();
    }*/
}