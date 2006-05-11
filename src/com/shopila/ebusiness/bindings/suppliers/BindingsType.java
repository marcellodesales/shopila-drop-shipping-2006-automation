/*
 * This class was automatically generated with 
 * <a href="http://www.castor.org">Castor 0.9.9</a>, using an XML
 * Schema.
 * $Id$
 */

package com.shopila.ebusiness.bindings.suppliers;

  //---------------------------------/
 //- Imported classes and packages -/
//---------------------------------/

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import org.exolab.castor.xml.MarshalException;
import org.exolab.castor.xml.Marshaller;
import org.exolab.castor.xml.Unmarshaller;
import org.exolab.castor.xml.ValidationException;
import org.xml.sax.ContentHandler;

/**
 * Class BindingsType.
 * @version  $Revision$ $Date$
 */
public class BindingsType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _tableTo
     */
    private java.lang.String _tableTo;

    /**
     * Field _sqls
     */
    private com.shopila.ebusiness.bindings.suppliers.Sqls _sqls;

    /**
     * Field _columns
     */
    private com.shopila.ebusiness.bindings.suppliers.Columns _columns;


      //----------------/
     //- Constructors -/
    //----------------/

    public BindingsType() 
     {
        super();
    } //-- com.shopila.ebusiness.bindings.suppliers.BindingsType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Returns the value of field 'columns'.
     * 
     * @return Columns
     * @return the value of field 'columns'.
     */
    public com.shopila.ebusiness.bindings.suppliers.Columns getColumns()
    {
        return this._columns;
    } //-- com.shopila.ebusiness.bindings.suppliers.Columns getColumns() 

    /**
     * Returns the value of field 'sqls'.
     * 
     * @return Sqls
     * @return the value of field 'sqls'.
     */
    public com.shopila.ebusiness.bindings.suppliers.Sqls getSqls()
    {
        return this._sqls;
    } //-- com.shopila.ebusiness.bindings.suppliers.Sqls getSqls() 

    /**
     * Returns the value of field 'tableTo'.
     * 
     * @return String
     * @return the value of field 'tableTo'.
     */
    public java.lang.String getTableTo()
    {
        return this._tableTo;
    } //-- java.lang.String getTableTo() 

    /**
     * Method isValid
     * 
     * 
     * 
     * @return boolean
     */
    public boolean isValid()
    {
        try {
            validate();
        }
        catch (org.exolab.castor.xml.ValidationException vex) {
            return false;
        }
        return true;
    } //-- boolean isValid() 

    /**
     * Method marshal
     * 
     * 
     * 
     * @param out
     */
    public void marshal(java.io.Writer out)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        
        Marshaller.marshal(this, out);
    } //-- void marshal(java.io.Writer) 

    /**
     * Method marshal
     * 
     * 
     * 
     * @param handler
     */
    public void marshal(org.xml.sax.ContentHandler handler)
        throws java.io.IOException, org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        
        Marshaller.marshal(this, handler);
    } //-- void marshal(org.xml.sax.ContentHandler) 

    /**
     * Sets the value of field 'columns'.
     * 
     * @param columns the value of field 'columns'.
     */
    public void setColumns(com.shopila.ebusiness.bindings.suppliers.Columns columns)
    {
        this._columns = columns;
    } //-- void setColumns(com.shopila.ebusiness.bindings.suppliers.Columns) 

    /**
     * Sets the value of field 'sqls'.
     * 
     * @param sqls the value of field 'sqls'.
     */
    public void setSqls(com.shopila.ebusiness.bindings.suppliers.Sqls sqls)
    {
        this._sqls = sqls;
    } //-- void setSqls(com.shopila.ebusiness.bindings.suppliers.Sqls) 

    /**
     * Sets the value of field 'tableTo'.
     * 
     * @param tableTo the value of field 'tableTo'.
     */
    public void setTableTo(java.lang.String tableTo)
    {
        this._tableTo = tableTo;
    } //-- void setTableTo(java.lang.String) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return BindingsType
     */
    public static com.shopila.ebusiness.bindings.suppliers.BindingsType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.suppliers.BindingsType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.suppliers.BindingsType.class, reader);
    } //-- com.shopila.ebusiness.bindings.suppliers.BindingsType unmarshal(java.io.Reader) 

    /**
     * Method validate
     * 
     */
    public void validate()
        throws org.exolab.castor.xml.ValidationException
    {
        org.exolab.castor.xml.Validator validator = new org.exolab.castor.xml.Validator();
        validator.validate(this);
    } //-- void validate() 

}
