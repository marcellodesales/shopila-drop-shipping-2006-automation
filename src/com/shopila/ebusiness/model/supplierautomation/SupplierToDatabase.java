/**
 * 
 */
package com.shopila.ebusiness.model.supplierautomation;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import com.shopila.ebusiness.bindings.suppliers.Column;
import com.shopila.ebusiness.bindings.suppliers.Columns;
import com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier;
import com.shopila.global.configuration.SystemProperties;
import com.shopila.global.dbconnectivity.DatabaseLayer;
import com.shopila.global.filemanager.text.TextFileManager;

/**
 * @author Marcello Sales
 *
 */
public class SupplierToDatabase {
		
	/*
	 * Copy from a datalayer to another
	 * @param dbFrom
	 * @param dbTo
	 * @param SQL
	 * @throws SQLException
	 * @see DatabaseLayer
	 * 
	 * ------------------
		Creating a new array with the colums name...
		It took 26172 ms
		or 26 s
		To copy everything from DBL to the DATABASE
		
		It took 26141 ms
		or 26 s
		To copy everything from DBL to the DATABASE
		-----------------
		Creating a new array with the colums name...
		It took 41719 ms
		or 41 s
		To copy everything from DBL to the DATABASE
		
		It took 41422 ms
		or 41 s
		To copy everything from DBL to the DATABASE
	 * 
	 
	public static void fullCopy(SupplierRepository sr, DatabaseLayer shopilaDL) throws SQLException{
	   
		ResultSet supplierRS = sr.getDl().select(sr.getRetrieveSQL());
		ResultSetMetaData rsmd = DatabaseLayer.getMetadata(supplierRS);
		
		shopilaDL.update(sr.getDeleteSQL());
				
		final int cols = rsmd.getColumnCount();
		int count = 0;
        long startTime = System.currentTimeMillis();
        
        shopilaDL.setPS(sr.getInsertShopilaSQL());
        
        String value = "";
		while (supplierRS.next()) {							
			for (int i = 0; i < cols; i++) {
				String col = rsmd.getColumnName(i+1);
				String dt = rsmd.getColumnTypeName(i+1);
				value = supplierRS.getString(col);
				value = (value == null) ? "" : value;
				if (dt.equals("CHAR") || dt.equals("VARCHAR")){
					shopilaDL.setStringValuePS(i+1,value);
					System.out.println("set string/char value");
				} else 
				if (dt.equals("FLOAT")) {
					shopilaDL.setDoubleValuePS(i+1,Double.valueOf(value));
					System.out.println("set float value");
				} else  
				if (dt.equals("INTEGER") || dt.equals("NUMBER")) {
					shopilaDL.setIntValuePS(i+1,Integer.parseInt(value));
					System.out.println("set integer value");
				} else {
					shopilaDL.setStringValuePS(i+1,value);
					System.out.println("set other.. value");
				}
				System.out.println(i+1+"="+col+" - ["+dt+"] - "+value);
			}
			shopilaDL.addBatchPS();
			System.out.println("Inserted to batch #="+ ++count +" from supplier "+sr.getName());
		}	
		System.out.println("It's going to execute Batch!!!!");
		shopilaDL.executeBatch();
		
        long stopTime = System.currentTimeMillis();
        System.out.println("It took "+(stopTime-startTime)+" ms for the supplier "+sr.getName());
        System.out.println("Starting for supplier "+supplierRS);        
*/
	
	public static void fullCopyOptimized(ShopilaSupplier ss, DatabaseLayer shopilaRepository) throws SQLException{
		
		//#### Create repositories connections
		RepositoriesFactory rf = RepositoriesFactory.getInstance();
		DatabaseLayer shopilaDL = shopilaRepository;
		DatabaseLayer supplierDL = rf.getSupplierRepository(ss.getName());

		//#### Retrieve all the original suppliers data
		String sql = ss.getBindings().getSqls().getSelect();
		ResultSet supplierRS = supplierDL.select(sql);
		ResultSetMetaData rsmd = DatabaseLayer.getMetadata(supplierRS);	

		//#### Delete all the suppliers data on Shopila Repository
		shopilaDL.update(ss.getBindings().getSqls().getDelete());
		shopilaRepository.commitTransaction();
		
		final int cols = rsmd.getColumnCount();
		int numberOfProducts = 0;
		String value = "";
        long startTime = System.currentTimeMillis();

        shopilaDL.setPS(ss.getBindings().getSqls().getInsert());        
        
        Columns colss = ss.getBindings().getColumns();

		while (supplierRS.next()) {	
			int aaa = 0;
			System.out.println();
			for (int i = 0; i < colss.getColumnCount(); i++) {
				aaa++;				
				String col = rsmd.getColumnName(colss.getColumn(i).getPosition());
				value = supplierRS.getString(col);
				value = (value == null) ? "" : value;
				value = (value.equals("null")) ? "" : value;
				
				//System.out.println("Col="+col+" Value="+value);
				
				if (colss.getColumn(i).getType().equals("STRING")){
					shopilaDL.setStringValuePS(i+1,value);
					//System.out.println("set string/char value");
				} else 
				if (colss.getColumn(i).getType().equals("FLOAT")) {
					value = value.replace(",","");
					value = value.equals("")? "0.0": value;
					//System.out.println("-FLOAT-->>>>>>>>>>>>>>   "+value);
					shopilaDL.setDoubleValuePS(i+1,Double.valueOf(value));
					//System.out.println("set float value");
				} else  
				if (colss.getColumn(i).getType().equals("INT")) {
					value = value.equals("")? "0": value;
					//System.out.println("-INT-->>>>>>>>>>>>>>   "+value);
					shopilaDL.setIntValuePS(i+1,Integer.parseInt(value));
					//System.out.println("set integer value");
				} else {
					//to privent problems
					shopilaDL.setStringValuePS(i+1,value);
					//System.out.println("set other.. String value");
					//System.exit(0);
				}								
			}				
			System.out.println("Inserted to batch #="+ ++numberOfProducts +" from supplier "+ss.getName());
			shopilaDL.addBatchPS();
			++numberOfProducts;
		}
		System.out.println();
		System.out.println("READY TO EXECUTE THE BATCH FROM THE SUPPLIER: "+ss.getName());
		shopilaDL.executeBatch();
		shopilaRepository.commitTransaction();
		supplierDL.close();	
		
		System.out.println();
        long stopTime = System.currentTimeMillis();
        System.out.println("It took "+(stopTime-startTime)+" ms for the supplier "+ss.getName());   
	}
	
/*	public static void petraSolve() throws SQLException, ClassNotFoundException{
		
		DatabaseLayer dlFrom = RepositoriesFactory.getInstance().getShopilaRepository();
		dlFrom.setAutoCommit(false);
		dlFrom.update("DELETE FROM \"Products Petra\"");
		ResultSet dataFromRS = dlFrom.select("SELECT * FROM \"Supplier-petra\"");
		//ResultSet dataFromRS = dlFrom.select("SELECT * FROM \"Products Petra\"");
		ResultSetMetaData rsmd = DatabaseLayer.getMetadata(dataFromRS);
				
		final int cols = rsmd.getColumnCount();        
        
		dlFrom.setPS("INSERT INTO \"Products Petra\" VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        
        String value = "";
        String check = "";
        int count = 0;
		nextRecord:
        while (dataFromRS.next()) {							
			for (int i = 0; i < cols; i++) {
				count = i+1;
				String col = rsmd.getColumnName(count);
				String dt = rsmd.getColumnTypeName(count);
				
				value = dataFromRS.getString(count);
				value = (value == null) ? "": value; 
				System.out.println(count+"="+col+" - ["+dt+"] - "+value);
				
				if (count == 4){
					value  = (value.equals("") || value.equals(" "))? "0" : value;
					dlFrom.setIntValuePS(count,Integer.valueOf(value));
					System.out.println("set int value "+Integer.valueOf(value));			
				} else
				if ((count  == 5) || (count == 7) 
						|| (count ==16) || (count  == 17) || (count  == 18)
						|| (count == 19) || (count  == 21)){

					if (value != null && !value.equals(" ") && !value.equals("")){
						dlFrom.setDoubleValuePS(count,Double.valueOf(value));
						System.out.println("set double value"+Double.valueOf(value));
					} else {
						dlFrom.setDoubleValuePS(count,0);
						System.out.println("set double value = 0");
					}
					
				} else { 
					dlFrom.setStringValuePS(count,value);
					System.out.println("set string/char value");	
				}
				System.out.println();
			}
			dlFrom.addBatchPS();
			//System.out.println("Inserted to batch #="+ ++count +" from supplier "+sr.getName());
		}	
		System.out.println("It's going to update petra problems Batch!!!!");
		dlFrom.executeBatch();
		
		dlFrom.commitTransaction();
		dlFrom.close();
	}	
	
/*	public static void connectRepository(){
		 final String DBURL = "jdbc:odbc:shopila-ebusiness"; 

		 System.out.println("Interacting with CSV file as if it were a true database."); 
		 try { 
	
			   Class.forName("sun.jdbc.odbc.JdbcOdbcDriver"); 
			   Connection conn = DriverManager.getConnection(DBURL,"",""); 
			   Statement st = conn.createStatement(); 
	
			   // Example of Select Query 
			   ResultSet rec = st.executeQuery("SELECT * FROM Pricing"); 
			   while (rec.next()) { 
				   System.out.println("SKU: "+ rec.getString("SKU")); 
			   } 		
		  } catch (Exception e){
			  e.printStackTrace();
		  }
	}
*/
	private static void csvWorking(){
		// TODO Auto-generated method stub
		 final String DBURL = "jdbc:odbc:supplier-dbl"; 

		  System.out.println("Interacting with CSV file as if it were a true database."); 
		  try { 

			   Class.forName("sun.jdbc.odbc.JdbcOdbcDriver"); 
			   Connection conn = DriverManager.getConnection(DBURL,"",""); 
			   Statement st = conn.createStatement(); 
	
			   // Example of Select Query      
			   ResultSet rs = st.executeQuery("SELECT * FROM [supplier-dbl.csv]");
			   
			   ResultSetMetaData rsmd = rs.getMetaData();

			   for (int i = 0; i < rsmd.getColumnCount(); i++) {
				   String columnName = rsmd.getColumnName(i+1);
			       String columnType = rsmd.getColumnTypeName(i+1);
			       System.out.println(columnName);
			       System.out.println(columnType);
			   }			   
			   
			   while (rs.next()) { 
			    System.out.println("UPC: "+ rs.getString("PRODUCT LINE")); 
			   } 
		  } catch (Exception e){
			  e.printStackTrace();
		  }
		   // Example of Insert 
/*		   System.out.println("Inserting Record");
		   String insertStatement = "INSERT INTO statebirds.txt values('Wyoming','Western Meadowlark')"; 
		   st.executeUpdate(insertStatement); 
		   // Confirm Insertion 
		   rec = st.executeQuery("SELECT StateBird FROM statebirds.txt where STATE='Wyoming'"); 
		   while (rec.next()) { 
		    System.out.println("Wyoming's State Bird is: "+ rec.getString("STATEBIRD")); 
		   }  
		  } catch (Exception e) {
		   e.printStackTrace(); 
		  }
		  */ 	
	}

	private static void xlsWorking(){
		// TODO Auto-generated method stub
		 final String DBURL = "jdbc:odbc:supplier-rothman"; 

		  System.out.println("Interacting with XLS file as if it were a true database."); 
		  try { 

			   Class.forName("sun.jdbc.odbc.JdbcOdbcDriver"); 
			   Connection conn = DriverManager.getConnection(DBURL,"",""); 
			   Statement st = conn.createStatement(); 
	
			   // Example of Select Query      
			   ResultSet rs = st.executeQuery("SELECT * FROM [Sheet1$]");
			   
			   ResultSetMetaData rsmd = rs.getMetaData();

			   for (int i = 0; i < rsmd.getColumnCount(); i++) {
				   String columnName = rsmd.getColumnName(i+1);
			       String columnType = rsmd.getColumnTypeName(i+1);
			       System.out.println("["+columnName+"] - " +columnType);
			       System.out.println();
			   }			   
			   
			   while (rs.next()) { 
			    System.out.println("UPC: "+ rs.getString("UPC")); 
			   } 
		  } catch (Exception e){
			  e.printStackTrace();
		  }
		   // Example of Insert 
/*		   System.out.println("Inserting Record");
		   String insertStatement = "INSERT INTO statebirds.txt values('Wyoming','Western Meadowlark')"; 
		   st.executeUpdate(insertStatement); 
		   // Confirm Insertion 
		   rec = st.executeQuery("SELECT StateBird FROM statebirds.txt where STATE='Wyoming'"); 
		   while (rec.next()) { 
		    System.out.println("Wyoming's State Bird is: "+ rec.getString("STATEBIRD")); 
		   }  
		  } catch (Exception e) {
		   e.printStackTrace(); 
		  }
		  */ 	
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		//csvWorking();	
		xlsWorking();
		long startTime, stopTime;
        startTime = System.currentTimeMillis();

	//	updateShopilaRepositoryFromSuppliers();		
        stopTime = System.currentTimeMillis();

    	System.out.println("It took "+(stopTime-startTime)+" ms");
    	System.out.println("or "+(stopTime-startTime)/1000+ " s");
    	System.out.println("To copy everything from DBL to the DATABASE");
		//connectRepository();
	
	}
		
}
