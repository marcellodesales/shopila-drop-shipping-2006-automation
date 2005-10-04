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
 * Class SqlsType.
 * 
 * @version $Revision$ $Date$
 */
public class SqlsType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _select
     */
    private java.lang.String _select;

    /**
     * Field _insert
     */
    private java.lang.String _insert;

    /**
     * Field _delete
     */
    private java.lang.String _delete;


      //----------------/
     //- Constructors -/
    //----------------/

    public SqlsType() 
     {
        super();
    } //-- com.shopila.ebusiness.bindings.suppliers.SqlsType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Returns the value of field 'delete'.
     * 
     * @return String
     * @return the value of field 'delete'.
     */
    public java.lang.String getDelete()
    {
        return this._delete;
    } //-- java.lang.String getDelete() 

    /**
     * Returns the value of field 'insert'.
     * 
     * @return String
     * @return the value of field 'insert'.
     */
    public java.lang.String getInsert()
    {
        return this._insert;
    } //-- java.lang.String getInsert() 

    /**
     * Returns the value of field 'select'.
     * 
     * @return String
     * @return the value of field 'select'.
     */
    public java.lang.String getSelect()
    {
        return this._select;
    } //-- java.lang.String getSelect() 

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
     * Sets the value of field 'delete'.
     * 
     * @param delete the value of field 'delete'.
     */
    public void setDelete(java.lang.String delete)
    {
        this._delete = delete;
    } //-- void setDelete(java.lang.String) 

    /**
     * Sets the value of field 'insert'.
     * 
     * @param insert the value of field 'insert'.
     */
    public void setInsert(java.lang.String insert)
    {
        this._insert = insert;
    } //-- void setInsert(java.lang.String) 

    /**
     * Sets the value of field 'select'.
     * 
     * @param select the value of field 'select'.
     */
    public void setSelect(java.lang.String select)
    {
        this._select = select;
    } //-- void setSelect(java.lang.String) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return SqlsType
     */
    public static com.shopila.ebusiness.bindings.suppliers.SqlsType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.suppliers.SqlsType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.suppliers.SqlsType.class, reader);
    } //-- com.shopila.ebusiness.bindings.suppliers.SqlsType unmarshal(java.io.Reader) 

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
