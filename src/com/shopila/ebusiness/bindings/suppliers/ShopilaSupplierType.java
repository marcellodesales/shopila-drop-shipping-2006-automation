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
 * Class ShopilaSupplierType.
 * @version  $Revision$ $Date$
 */
public class ShopilaSupplierType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _id
     */
    private java.lang.String _id;

    /**
     * Field _name
     */
    private java.lang.String _name;

    /**
     * Field _repository
     */
    private com.shopila.ebusiness.bindings.suppliers.Repository _repository;

    /**
     * Field _bindings
     */
    private com.shopila.ebusiness.bindings.suppliers.Bindings _bindings;


      //----------------/
     //- Constructors -/
    //----------------/

    public ShopilaSupplierType() 
     {
        super();
    } //-- com.shopila.ebusiness.bindings.suppliers.ShopilaSupplierType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Returns the value of field 'bindings'.
     * 
     * @return Bindings
     * @return the value of field 'bindings'.
     */
    public com.shopila.ebusiness.bindings.suppliers.Bindings getBindings()
    {
        return this._bindings;
    } //-- com.shopila.ebusiness.bindings.suppliers.Bindings getBindings() 

    /**
     * Returns the value of field 'id'.
     * 
     * @return String
     * @return the value of field 'id'.
     */
    public java.lang.String getId()
    {
        return this._id;
    } //-- java.lang.String getId() 

    /**
     * Returns the value of field 'name'.
     * 
     * @return String
     * @return the value of field 'name'.
     */
    public java.lang.String getName()
    {
        return this._name;
    } //-- java.lang.String getName() 

    /**
     * Returns the value of field 'repository'.
     * 
     * @return Repository
     * @return the value of field 'repository'.
     */
    public com.shopila.ebusiness.bindings.suppliers.Repository getRepository()
    {
        return this._repository;
    } //-- com.shopila.ebusiness.bindings.suppliers.Repository getRepository() 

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
     * Sets the value of field 'bindings'.
     * 
     * @param bindings the value of field 'bindings'.
     */
    public void setBindings(com.shopila.ebusiness.bindings.suppliers.Bindings bindings)
    {
        this._bindings = bindings;
    } //-- void setBindings(com.shopila.ebusiness.bindings.suppliers.Bindings) 

    /**
     * Sets the value of field 'id'.
     * 
     * @param id the value of field 'id'.
     */
    public void setId(java.lang.String id)
    {
        this._id = id;
    } //-- void setId(java.lang.String) 

    /**
     * Sets the value of field 'name'.
     * 
     * @param name the value of field 'name'.
     */
    public void setName(java.lang.String name)
    {
        this._name = name;
    } //-- void setName(java.lang.String) 

    /**
     * Sets the value of field 'repository'.
     * 
     * @param repository the value of field 'repository'.
     */
    public void setRepository(com.shopila.ebusiness.bindings.suppliers.Repository repository)
    {
        this._repository = repository;
    } //-- void setRepository(com.shopila.ebusiness.bindings.suppliers.Repository) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return ShopilaSupplierType
     */
    public static com.shopila.ebusiness.bindings.suppliers.ShopilaSupplierType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.suppliers.ShopilaSupplierType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.suppliers.ShopilaSupplierType.class, reader);
    } //-- com.shopila.ebusiness.bindings.suppliers.ShopilaSupplierType unmarshal(java.io.Reader) 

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
