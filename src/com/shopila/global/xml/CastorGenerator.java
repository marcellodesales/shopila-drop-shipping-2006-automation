package com.shopila.global.xml;
/*
 * @created 13/07/2004 14:39:19
 * <a href=mailto:masj2@cin.ufpe.br>Marcello Alves de Sales Junior</a>
 * Motorola Brazil Design Center
 * Software Test Program
 * CIn / UFPE / Brazil
 * 
 * Copyright © 2004 by Motorola Inc.
 * This document and the information contained in it is 
 * CONFIDENTIAL INFORMATION of Motorola, and shall not be
 * used, or published, or disclosed, or disseminated outside
 * of Motorola in whole or in part without Motorola’s consent.
 * 
 * This document contains trade secrets of Motorola. Reverse 
 * engineering of any or all of the information in this 
 * document is prohibited. The copyright notice does not imply
 * publication of this document.
 * */
 
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.Vector;

import org.exolab.castor.builder.SourceGenerator;

/*import com.shopila.global.configuration.bindings.suppliers.Bindings;
import com.shopila.global.configuration.bindings.suppliers.Column;
import com.shopila.global.configuration.bindings.suppliers.Columns;
import com.shopila.global.configuration.bindings.suppliers.Repository;
import com.shopila.global.configuration.bindings.suppliers.ShopilaSupplier;
import com.shopila.global.configuration.bindings.suppliers.Sqls;
import com.shopila.global.configuration.bindings.suppliers.Suppliers;

/**
 * @author Marcello Alvesy de Sales Junior <BR>
 * email: <a href=mailto:masj2@cin.ufpe.br>masj2@cin.ufpe.br</a> <BR>
 * @created 13/07/2004 14:39:19
 */

public class CastorGenerator {

   /* private static void readUpdate(){
        String id = "1128199253109";
        String file = "resource/bindings/xml/suppliers-"+id+".xml";
        
        try {
            FileReader reader = new FileReader(file);
            Suppliers suppliers = (Suppliers)Suppliers.unmarshal(reader);
            
            System.out.println((suppliers.getSupplier(0)).getName());
            
        } catch (MarshalException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ValidationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException ioe){
            ioe.printStackTrace();
        }
                    
    }
/*    
    private static void createNew(){
        Date today = new Date();
        String id = String.valueOf(today.getTime());
        
        ExecutionWizard exec = new ExecutionWizard(today);
        
        Platform pf = new Platform("p2k","C650","LIBVFFSOAP344");
        TestCentralInfo tci = new TestCentralInfo("WMJ011","cyle_testcentral","automatic tests");
        NeededFiles nf = new NeededFiles("c:/configuration.cfg","c:/test_auto/lib/testcases.jar","c:/testList.list");
        
        exec.setPlatform(pf);
        exec.setTestCentralInfo(tci);
        exec.setNeededFiles(nf);
                
        try {
            FileWriter writer = new FileWriter("bindings/xml/execution-"+id+".ptf");
            exec.marshal(writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
  */  
	
    private static synchronized String getNewID(){
        return String.valueOf((new Date()).getTime());
    }
   /* 
    private static ShopilaSupplier createNewSupplier(String name, Repository re, Bindings bi){
    	ShopilaSupplier su = new ShopilaSupplier();
        su.setId(getNewID());
        su.setName(name);
        
        su.setRepository(re);
        su.setBindings(bi);        
        return su;
    }
    
    private static Repository createNewRepository(String src, String url, String driver, String user, String password){
        Repository re1 = new Repository();
        re1.setSrc(src);
        re1.setUrl(url);
        re1.setDriver(driver);
        re1.setUser(user);
        re1.setPassword(password);
        return re1;
    }
    
    private static Sqls createNewSqls(String selectSQL, String insertSQL, String deleteSQL){
        //SQL Section ---------------------------------------
        Sqls sqls1 = new Sqls();
        sqls1.setDelete(deleteSQL);
        sqls1.setInsert(insertSQL);
        sqls1.setSelect(selectSQL);
        return sqls1;
    }
    
    private static Bindings createNewBindings(String tableToName, Vector<Column> cols, Sqls sqls){
        Bindings bi1 = new Bindings();
        bi1.setTableTo(tableToName);

        final int size = cols.size();
        //Columns Section ---------------------------------------
        Columns cols1 = new Columns();
        Column colss1[] = new Column[size];
        
        for (int i = 0; i < size; i++) 
            colss1[i] = cols.get(i);
                
        //Final Section ---------------------------------------
        cols1.setColumn(colss1);
        bi1.setColumns(cols1);
        bi1.setSqls(sqls);
    	return bi1;
    }
    
    private static Column createNewColumn(int position, String type){
    	Column col = new Column();
    	col.setPosition(position);
    	col.setType(type);
    	return col;
    }
    
	private static void createSuppliers(){    

		//########## DBL #####################################################
		Repository re = createNewRepository("supplier-dbl.csv"
											,"jdbc:odbc:supplier-dbl"
											,"sun.jdbc.odbc.JdbcOdbcDriver"
											,"","");
		
		Sqls sqls = createNewSqls("SELECT * FROM [supplier-dbl.csv]"
								  ,"INSERT INTO \"Products DBL\" VALUES (?,?,?,?,?,?,?,?,?,?)"
								  ,"DELETE FROM \"Products DBL\"");
		
		Vector<Column> cols = new Vector<Column>();
		cols.add(createNewColumn(3,"INT"));
		cols.add(createNewColumn(4,"FLOAT"));
		cols.add(createNewColumn(6,"FLOAT"));
		cols.add(createNewColumn(15,"FLOAT"));
		cols.add(createNewColumn(16,"FLOAT"));
		cols.add(createNewColumn(17,"FLOAT"));
		cols.add(createNewColumn(18,"FLOAT"));
		cols.add(createNewColumn(20,"FLOAT"));
		
		Bindings bi = createNewBindings("Products DBL",cols,sqls);
		ShopilaSupplier su1 = createNewSupplier("DBL",re,bi);

		//########## Petra #####################################################
		Repository re2 = createNewRepository("supplier-petra.csv"
											,"jdbc:odbc:supplier-petra"
											,"sun.jdbc.odbc.JdbcOdbcDriver"
											,"","");

		Sqls sqls2 = createNewSqls("SELECT * FROM [supplier-petra.csv]"
								  ,"INSERT INTO \"Supplier-petra\" VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
								  ,"DELETE FROM \"Supplier-petra\"");
		
		Vector<Column> cols2 = new Vector<Column>();
		cols2.add(createNewColumn(3,"FLOAT"));
		cols2.add(createNewColumn(4,"INT"));
		cols2.add(createNewColumn(5,"FLOAT"));
		cols2.add(createNewColumn(8,"INT"));
		cols2.add(createNewColumn(9,"INT"));        
				
		Bindings bi2 = createNewBindings("Supplier-petra",cols2,sqls2);
		ShopilaSupplier su2 = createNewSupplier("Petra",re2,bi2);
		
		//########## Rothman #####################################################
		Repository re3 = createNewRepository("supplier-rothman.xls"
											,"jdbc:odbc:supplier-rothman"
											,"sun.jdbc.odbc.JdbcOdbcDriver"
											,"","");

		Sqls sqls3 = createNewSqls("SELECT * FROM [Sheet1$]"
								   ,"INSERT INTO \"Products Rothman\" VALUES (?,?,?,?,?,?)"
								   ,"DELETE FROM \"Products Rothman\"");
		
		Vector<Column> cols3 = new Vector<Column>();
		cols3.add(createNewColumn(2,"FLOAT"));
		cols3.add(createNewColumn(3,"FLOAT"));
		cols3.add(createNewColumn(4,"INT"));      
		
		Bindings bi3 = createNewBindings("Products Rothman",cols3,sqls3);
		ShopilaSupplier su3 = createNewSupplier("Rothman",re3,bi3);		

		//########## Rothman #####################################################
		Repository re4 = createNewRepository("supplier-tball.xls"
											,"jdbc:odbc:supplier-tball"
											,"sun.jdbc.odbc.JdbcOdbcDriver"
											,"","");

		Sqls sqls4 = createNewSqls("SELECT * FROM [Sheet1$]"
								   ,"INSERT INTO \"Products Tball\" VALUES (?,?,?,?,?,?)"
								   ,"DELETE FROM \"Products Tball\"");
		
		Vector<Column> cols4 = new Vector<Column>();
		cols4.add(createNewColumn(3,"INT"));
		cols4.add(createNewColumn(4,"FLOAT"));
		cols4.add(createNewColumn(5,"FLOAT"));      
		cols4.add(createNewColumn(7,"FLOAT"));		

		Bindings bi4 = createNewBindings("Products Tball",cols4,sqls4);
		ShopilaSupplier su4 = createNewSupplier("Tball",re4,bi4);		

        Suppliers suppliers = new Suppliers();
        ShopilaSupplier suppls[] = new ShopilaSupplier[4];
        suppls[0] = su1;
        suppls[1] = su2;
        suppls[2] = su3;
        suppls[3] = su4;
        suppliers.setShopilaSupplier(suppls);
        
        try {
            FileWriter writer = new FileWriter("config/suppliers.xml");
            suppliers.marshal(writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	private static void createNewRepositoy(){
        Date today = new Date();
        String id = String.valueOf(today.getTime());

        Repositories rs = new Repositories();
        
        ShopilaRepository sr[] = new ShopilaRepository[3];
        
        ShopilaRepository r1 = new ShopilaRepository();
        r1.setId(id);
        r1.setName("MSAccess");
        r1.setDriver("sun.jdbc.odbc.JdbcOdbcDriver");
        r1.setUrl("jdbc:odbc:shopila-ebusiness");
        r1.setUsr("");
        r1.setPwd("");

        ShopilaRepository r2 = new ShopilaRepository();
        r2.setId(id+1);
        r2.setName("MySQL");
        r2.setDriver("org.mysql.server.Driver");
        r2.setUrl("jdbc:mysql:mysql.1and1.com");
        r2.setUsr("shopila");
        r2.setPwd("utn29oad");
        
        ShopilaRepository r3 = new ShopilaRepository();
        r3.setId(id+4);
        r3.setName("PostgreSQL");
        r3.setDriver("org.postgresql.server.Driver");
        r3.setUrl("jdbc:pg:localhost");
        r3.setUsr("shopila");
        r3.setPwd("utn29oad");

        sr[0] = r1;
        sr[1] = r2;
        sr[2] = r3;
        
        rs.setShopilaRepository(sr);
        
        try {
            FileWriter writer = new FileWriter("resource/bindings/xml/repository-"+id+".xml");
            rs.marshal(writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	*/
    public static void main(String[] args) throws IOException {
        SourceGenerator srg = new SourceGenerator();
        srg.generateSource("resource/bindings/xsd/suppliers.xsd","com.shopila.ebusiness.bindings.suppliers");
        srg.generateSource("resource/bindings/xsd/repositories.xsd","com.shopila.ebusiness.bindings.repositories");
        //createSuppliers();
        //createNewRepositoy();
        //readUpdate();
    }
}
