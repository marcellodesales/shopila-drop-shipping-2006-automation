/*
 * This class was automatically generated with 
 * <a href="http://www.castor.org">Castor 0.9.9</a>, using an XML
 * Schema.
 * $Id$
 */

package com.shopila.ebusiness.bindings.repositories;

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
 * Class ShopilaRepositoryType.
 * 
 * @version $Revision$ $Date$
 */
public class ShopilaRepositoryType implements java.io.Serializable {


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
     * Field _url
     */
    private java.lang.String _url;

    /**
     * Field _driver
     */
    private java.lang.String _driver;

    /**
     * Field _usr
     */
    private java.lang.String _usr;

    /**
     * Field _pwd
     */
    private java.lang.String _pwd;


      //----------------/
     //- Constructors -/
    //----------------/

    public ShopilaRepositoryType() 
     {
        super();
    } //-- com.shopila.ebusiness.bindings.repositories.ShopilaRepositoryType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Returns the value of field 'driver'.
     * 
     * @return String
     * @return the value of field 'driver'.
     */
    public java.lang.String getDriver()
    {
        return this._driver;
    } //-- java.lang.String getDriver() 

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
     * Returns the value of field 'pwd'.
     * 
     * @return String
     * @return the value of field 'pwd'.
     */
    public java.lang.String getPwd()
    {
        return this._pwd;
    } //-- java.lang.String getPwd() 

    /**
     * Returns the value of field 'url'.
     * 
     * @return String
     * @return the value of field 'url'.
     */
    public java.lang.String getUrl()
    {
        return this._url;
    } //-- java.lang.String getUrl() 

    /**
     * Returns the value of field 'usr'.
     * 
     * @return String
     * @return the value of field 'usr'.
     */
    public java.lang.String getUsr()
    {
        return this._usr;
    } //-- java.lang.String getUsr() 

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
     * Sets the value of field 'driver'.
     * 
     * @param driver the value of field 'driver'.
     */
    public void setDriver(java.lang.String driver)
    {
        this._driver = driver;
    } //-- void setDriver(java.lang.String) 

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
     * Sets the value of field 'pwd'.
     * 
     * @param pwd the value of field 'pwd'.
     */
    public void setPwd(java.lang.String pwd)
    {
        this._pwd = pwd;
    } //-- void setPwd(java.lang.String) 

    /**
     * Sets the value of field 'url'.
     * 
     * @param url the value of field 'url'.
     */
    public void setUrl(java.lang.String url)
    {
        this._url = url;
    } //-- void setUrl(java.lang.String) 

    /**
     * Sets the value of field 'usr'.
     * 
     * @param usr the value of field 'usr'.
     */
    public void setUsr(java.lang.String usr)
    {
        this._usr = usr;
    } //-- void setUsr(java.lang.String) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return ShopilaRepositoryType
     */
    public static com.shopila.ebusiness.bindings.repositories.ShopilaRepositoryType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.repositories.ShopilaRepositoryType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.repositories.ShopilaRepositoryType.class, reader);
    } //-- com.shopila.ebusiness.bindings.repositories.ShopilaRepositoryType unmarshal(java.io.Reader) 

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
