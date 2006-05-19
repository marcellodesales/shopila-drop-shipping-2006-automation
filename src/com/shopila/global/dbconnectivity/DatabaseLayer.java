package com.shopila.global.dbconnectivity;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;

import com.shopila.global.configuration.PropertiesSet;

public class DatabaseLayer {

	private Connection connection;
	private Statement statement;
	private PreparedStatement preStatement;
	private String url;
	private String driver;
	private String user;
	private String password;

	/**
	 * Gets a new DatabaseLayer instance in an eager way.
	 * @param dbURL - the url to connect the database. The protocol:drivername:datasource
	 * @param driverName - the name of the driver java component 
	 * @param username - user name to connect to the database
	 * @param password - the password to connect to the database
	 * @return a new instance of @see DatabaseLayer
	 * @throws ClassNotFoundException if the driverName specified couldn't be found on classpath
	 * @throws SQLException
	 */
	public static DatabaseLayer getNewInstance(String dbURL, String driverName, String username, String password) throws ClassNotFoundException, SQLException {		
		return new DatabaseLayer(dbURL, driverName, username,password);
	}
	
	public static DatabaseLayer getNewInstance(String fileSrc, String driverName) throws ClassNotFoundException, SQLException {
		return new DatabaseLayer(fileSrc, driverName);		
	}	
	
	/**
	 * Gets connection to a MS Access Database file
	 * @param fileName
	 * @return
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public static DatabaseLayer getNewInstance(String fileName) throws ClassNotFoundException, SQLException {
		return new DatabaseLayer(fileName);
	}
	
	/**
	 * Creates a new DatabaseLayer. The constructor is accessed only via
	 * DatabaseLayer.getInstance(...) method.
	 * @param dbURL
	 * @param driverName
	 * @param user
	 * @param password
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	private DatabaseLayer(String dbURL, String driverName, String user, String password) throws ClassNotFoundException, SQLException{
		this.url = dbURL;
		this.driver = driverName;
		this.user = user;
		this.password = password;
		System.out.println("Database: "+this.url+" "+this.driver+" ");
		this.connect();
	}
	
	private DatabaseLayer(String fileName, String driverName) throws ClassNotFoundException, SQLException{
		this.driver = driverName;
		this.connect(fileName);
	}
	
	private DatabaseLayer(String fileName) throws ClassNotFoundException, SQLException{
		this.connect(fileName);
	}
	
	/**
	 * Connects to the database.
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	private void connect() throws ClassNotFoundException, SQLException{
		Class.forName(this.driver); 
		this.connection = DriverManager.getConnection(this.url,this.user,this.password); 
		this.statement = this.connection.createStatement(); 		
	}
	
	private void connect(String fileName) throws ClassNotFoundException, SQLException{
        
		Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
        // set this to a MS Access DB you have on your machine
        String database = "jdbc:odbc:driver={MicroSoft Access Driver (*.mdb)};DBQ="+fileName;
        // now we can get the connection from the DriverManager
        System.out.println(database);
        this.connection = DriverManager.getConnection(database,"","");
        this.statement = this.connection.createStatement();
	}
	
	/**
	 * Returns a single statement ResultSet. Used for single operations
	 * @param SQL the statement against the database source.
	 * @return a new ResultSet. @see ResultSet
	 * @throws SQLException
	 */
	public ResultSet select(String SQL) throws SQLException{
		return this.statement.executeQuery(SQL);
	} 
	
	/**
	 * Executes the stored procedure on the Database.
	 * @param name
	 * @return 
	 * @throws SQLException
	 */
	public ResultSet storedProcedure(String name) throws SQLException{
		CallableStatement cs = this.connection.prepareCall("{call "+name+"}");
		return cs.executeQuery();
	}
	
	/**
	 * Executes the stored procedure 'name' on the database that do not return any result set.
	 * @param name
	 * @throws SQLException
	 */
	public void storedProcedureNullResult(String name) throws SQLException{
		CallableStatement cs = this.connection.prepareCall("{call "+name+"}");
		cs.executeUpdate();
	}
	
	/**
	 * Executes the stored procedure on the Database.
	 * @param name
	 * @return 
	 * @throws SQLException
	 */
	public boolean storedProcedureWithoutResult(String name) throws SQLException{
		CallableStatement cs = this.connection.prepareCall("{call "+name+"}");
		return (cs.executeUpdate() == 2);
	}
	
	
	/**
	 * Set a PreparedStatement @see PreparedStatement using an SQL.
	 * After that, the method @see DatabaseLayer.setValuesPS(...) must
	 * be used to determin the column values.
	 * @param SQL - The SQL statement in the format of preformated
	 * statement such as in "SELECT * FROM books WHERE ID=?"
	 * @throws SQLException
	 */
	public void setPS(String SQL) throws SQLException{
		this.preStatement = this.connection.prepareStatement(SQL);
	}
		
	/**
	 * Sets the value for each column position of a @see PreparedStatement
	 * @param position - is the column position on the SQL used to consctruct
	 * the PreparedStatement.
	 * @param value - is the value to be used
	 * @throws SQLException
	 */
	public void setStringValuePS(int position, String value) throws SQLException{
		this.preStatement.setString(position,value);
	}
	
	public void setDoubleValuePS(int position, double value) throws SQLException{
		this.preStatement.setDouble(position,value);
	}
	
	public void setFloatValuePS(int position, float value) throws SQLException{
		this.preStatement.setFloat(position,value);
	}
	
	public void setIntValuePS(int position, int value) throws SQLException{
		this.preStatement.setInt(position,value);
	}

	
	/**
	 * Updates a repository using the PreparedStatement.
	 * @throws SQLException
	 */
	public void updatePS() throws SQLException{
		this.preStatement.executeUpdate();
	}
	
	/**
	 * Executes an update to the database. The used SQL types are
	 * INSERT, UPDATE or DELETE.
	 * @param SQL
	 * @throws SQLException
	 */
	public void update(String SQL) throws SQLException{
		this.statement.executeUpdate(SQL);
	} 
	
	public void dropTable(String tableName) throws SQLException{
		this.statement.execute("drop table "+tableName);
	}
	
	/**
	 * Closes the connection of statements and the connection to the 
	 * database.
	 * @throws SQLException
	 */
	public void close() throws SQLException{
       	if (this.statement != null)
       		this.statement.close();
       	else 
       	if (this.preStatement != null) 
       		this.preStatement.close();
       	this.connection.close();
	}
	
	/**
	 * Gets the @see ResultSetMetaData from a result set
	 * @param rs
	 * @return the ResultSetMetaData from the given ResultSet
	 * @throws SQLException
	 */
	public static ResultSetMetaData getMetadata(ResultSet rs) throws SQLException{
		return rs.getMetaData();
	}
	
	public void setAutoCommit(boolean autocommit) throws SQLException{
		this.connection.setAutoCommit(autocommit);
	}
	
	public void createStatement() throws SQLException{
		this.connection.createStatement();
	}
	
	public void addBatchPS() throws SQLException{
		this.preStatement.addBatch();
	}
	
	public int[] executeBatch() throws SQLException{
		return this.preStatement.executeBatch();
	}
	
	public void commitTransaction() throws SQLException{
		this.connection.commit();
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			//DatabaseLayer db = DatabaseLayer.getInstance("jdbc:odbc:PostgreSQL","root","utn29oad");
			DatabaseLayer db = DatabaseLayer.getNewInstance("jdbc:odbc:shopila-ebusiness","sun.jdbc.odbc.JdbcOdbcDriver","","");
			//db.update("INSERT INTO ProductsDBL values('SHOPILA-002','SHOP','Shopila New Product to Update the world','Now Desc 2','123.99','1000','3.4','123456789012','0','0')");
			
			db.setPS("INSERT INTO ProductsDBL values(?,?,?,?,?,?,?,?,?,?)");
			db.setStringValuePS(1,"SHOPILA-002");
			db.setStringValuePS(2,"SHOP");
			db.setStringValuePS(3,"Shopila New Product to Update the world");
			db.setStringValuePS(4,"Now Desc 2");
			db.setStringValuePS(5,"123.99");
			db.setStringValuePS(6,"1000");
			db.setStringValuePS(7,"3.4");
			db.setStringValuePS(8,"123456789012");
			db.setStringValuePS(9,"0");
			db.setStringValuePS(10,"10");
			db.updatePS();
			
			//db.update("INSERT INTO ProductsDBL values('SHOPILA-002','SHOP','Shopila New Product to Update the world','Now Desc 2','123.99','1000','3.4','123456789012','0','0')");
			
			ResultSet rs = db.select("SELECT * FROM ProductsDBL"); 
			
			while (rs.next()) { 
				System.out.println("SKU: "+ rs.getString("Product")); 
			} 		
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
