package com.shopila.ebusiness.model.supplierautomation;

import com.shopila.ebusiness.bindings.suppliers.Suppliers;
import com.shopila.global.configuration.SystemProperties;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Map;

public class RepositoriesFactory {

	/**
	 * It's the main repository
	 */
	private static DatabaseLayer shopilaRepository;
	private static DatabaseLayer supplierDblDL;
	private static DatabaseLayer supplierPetraDL;
	private static DatabaseLayer supplierRothmanDL;
	private static DatabaseLayer supplierTballDL;
	
	/**
	 * @uml.property  name="suppliersPool"
	 * @uml.associationEnd  qualifier="key:java.lang.Object com.shopila.global.dbconnectivity.DatabaseLayer"
	 */
	private Map<String,DatabaseLayer> suppliersPool = new Hashtable<String,DatabaseLayer>();
	
	//private DatabaseLayer supplierTechdataDL;
	
	/**
	 * Singleton instance...
	 */
	private static RepositoriesFactory singleton;

	private RepositoriesFactory() {
	}

	/**
	 * Get's an isntance of this singleton...
	 */
	public synchronized static RepositoriesFactory getInstance() {
		if (singleton == null) {
			singleton = new RepositoriesFactory();
		}
		return singleton;
	}
	
	/**
	 * @return  the DatabaseLayer for the Shopila repository.
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @see  DatabaseLayer
	 * @uml.property  name="shopilaRepository"
	 */
	public DatabaseLayer getShopilaRepository() throws SQLException{
//		if (shopilaRepository == null){
//			try {
//				shopilaRepository = SystemProperties.getInstance().getShopilaRepositoryDatabaseLayer("ACCESS");
//			} catch (ClassNotFoundException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			} catch (SQLException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		} 
//		return shopilaRepository;
		try {
			return SystemProperties.getInstance().getShopilaRepositoryDatabaseLayer("ACCESS");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * @return the DatabaseLayer for the Shopila repository.
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @throws ClassNotFoundException 
	 * @see DatabaseLayer
	 */
	public DatabaseLayer getNewShopilaRepository() throws SQLException, ClassNotFoundException{
		return SystemProperties.getInstance().getShopilaRepositoryDatabaseLayer("ACCESS");
	}
	
	/**
	 * @param name
	 * @return a generic DatabaseLayer connection for a given supplier repository name.
	 * @throws SQLException
	 */
	public DatabaseLayer getSupplierRepository(String name) throws SQLException{
		DatabaseLayer repositoryDL = this.suppliersPool.get(name);
		try {
			
			if (repositoryDL == null){
				repositoryDL = SystemProperties.getInstance().getSupplierRepositoryDatabaseLayer(name);
				this.suppliersPool.put(name,repositoryDL);
			}
			 
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return repositoryDL;
	}
	
	/**
	 * @return The DatabaseLayer for the supplier 'DBL'
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @see DatabaseLayer
	 */
	public DatabaseLayer getDBLRepository() throws ClassNotFoundException, SQLException{
		if (supplierDblDL == null){
			supplierDblDL = SystemProperties.getInstance().getSupplierRepositoryDatabaseLayer("DBL");
		} 
		return supplierDblDL;		
	}
	
	/**
	 * @return The DatabaseLayer for the supplier 'Rothman'
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @see DatabaseLayer
	 */
	public DatabaseLayer getRothmanRepository() throws ClassNotFoundException, SQLException{		
		if (supplierRothmanDL == null){
			supplierRothmanDL = SystemProperties.getInstance().getSupplierRepositoryDatabaseLayer("ROTHMAN");
		} 
		return supplierRothmanDL;		
	}
	
	/**
	 * @return The DatabaseLayer for the supplier 'Tball'
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @see DatabaseLayer
	 */
	public DatabaseLayer getTballRepository() throws ClassNotFoundException, SQLException{
		if (supplierTballDL == null){
			supplierTballDL = SystemProperties.getInstance().getSupplierRepositoryDatabaseLayer("TBALL");
		} 
		return supplierTballDL;		
	}
	
	/**
	 * @return The DatabaseLayer for the supplier 'Petra'
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @see DatabaseLayer
	 */
	public DatabaseLayer getPetraRepository() throws ClassNotFoundException, SQLException{
		if (supplierPetraDL == null){
			supplierPetraDL = SystemProperties.getInstance().getSupplierRepositoryDatabaseLayer("PETRA");
		} 
		return supplierPetraDL;		
	}
	
	/**
	 * @return the repositories...
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public Suppliers getSupplierRepositories() throws ClassNotFoundException, SQLException{		
		return SystemProperties.getInstance().getSuppliers();
	}
	
	public DatabaseLayer getImageListRepository() throws ClassNotFoundException, SQLException{
		return DatabaseLayer.getNewInstance("jdbc:odbc:shopila-images","sun.jdbc.odbc.JdbcOdbcDriver","","");
	}
}