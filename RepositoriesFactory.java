package com.shopila.ebusiness.model.supplierautomation;

import java.sql.SQLException;

import com.shopila.global.configuration.PropertiesSet;
import com.shopila.global.configuration.PropertySetToBusinessLogic;
import com.shopila.global.configuration.ResourceManager;
import com.shopila.global.configuration.SystemProperties;
import com.shopila.global.dbconnectivity.DatabaseLayer;

public class RepositoriesFactory {
	
	private final int REPOSITORY_NUMBER = 0;

	private ResourceManager rm = ResourceManager.getInstance();
	
	/*
	 * Singleton instance...
	 */
	private static RepositoriesFactory singleton;

	private RepositoriesFactory() {
	}

	/*
	 * Get's an isntance of this singleton...
	 */
	public synchronized static RepositoriesFactory getInstance() {
		if (singleton == null) {
			singleton = new RepositoriesFactory();
		}
		return singleton;
	}
	
	/**
	 * @return the repositories...
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public DatabaseLayer getShopilaRepository() throws ClassNotFoundException, SQLException{		
		String url    = this.rm.getProperty("repository."+REPOSITORY_NUMBER+".url");
		String usr    = this.rm.getProperty("repository."+REPOSITORY_NUMBER+".usr");
		String pwd    = this.rm.getProperty("repository."+REPOSITORY_NUMBER+".pwd");
		String driver = this.rm.getProperty("repository."+REPOSITORY_NUMBER+".driver");
		return DatabaseLayer.getInstance(url,driver,usr,pwd);
	}
	
	/**
	 * @return the repositories...
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public SupplierRepository[] getSupplierRepositories() throws ClassNotFoundException, SQLException{
		
		int supplierNum = Integer.valueOf(this.rm.getProperty("suppliers.number"));
		DatabaseLayer supplierDL = null;
		SupplierRepository[] repositories = new SupplierRepository[supplierNum];
		
		for (int i = 0; i < supplierNum; i++) {
			String name   = this.rm.getProperty("supplier."+i+".name");
			String src    = this.rm.getProperty("supplier."+i+".src");
			String sqlIns = this.rm.getProperty("supplier."+i+".sql-insert");
			String sqlRet = this.rm.getProperty("supplier."+i+".sql-retrieve");
			String sqlDel = this.rm.getProperty("supplier."+i+".sql-delete");
			
			String url    = this.rm.getProperty("supplier."+i+".url");
			String driver = this.rm.getProperty("supplier."+i+".driver");
			String usr    = this.rm.getProperty("supplier."+i+".usr");
			String pwd    = this.rm.getProperty("supplier."+i+".pwd");
			
			supplierDL = DatabaseLayer.getInstance(url,driver,usr,pwd);
			repositories[i] = SupplierRepository.getInstance(name,sqlRet,sqlDel,sqlIns,src,supplierDL);
		}
		return repositories;
	}
}