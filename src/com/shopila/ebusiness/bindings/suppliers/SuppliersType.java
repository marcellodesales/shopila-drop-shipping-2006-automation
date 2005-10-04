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
import java.util.Enumeration;
import java.util.Vector;
import org.exolab.castor.xml.MarshalException;
import org.exolab.castor.xml.Marshaller;
import org.exolab.castor.xml.Unmarshaller;
import org.exolab.castor.xml.ValidationException;
import org.xml.sax.ContentHandler;

/**
 * Class SuppliersType.
 * 
 * @version $Revision$ $Date$
 */
public class SuppliersType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _shopilaSupplierList
     */
    private java.util.Vector _shopilaSupplierList;


      //----------------/
     //- Constructors -/
    //----------------/

    public SuppliersType() 
     {
        super();
        _shopilaSupplierList = new Vector();
    } //-- com.shopila.ebusiness.bindings.suppliers.SuppliersType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Method addShopilaSupplier
     * 
     * 
     * 
     * @param vShopilaSupplier
     */
    public void addShopilaSupplier(com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier vShopilaSupplier)
        throws java.lang.IndexOutOfBoundsException
    {
        _shopilaSupplierList.addElement(vShopilaSupplier);
    } //-- void addShopilaSupplier(com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) 

    /**
     * Method addShopilaSupplier
     * 
     * 
     * 
     * @param index
     * @param vShopilaSupplier
     */
    public void addShopilaSupplier(int index, com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier vShopilaSupplier)
        throws java.lang.IndexOutOfBoundsException
    {
        _shopilaSupplierList.insertElementAt(vShopilaSupplier, index);
    } //-- void addShopilaSupplier(int, com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) 

    /**
     * Method enumerateShopilaSupplier
     * 
     * 
     * 
     * @return Enumeration
     */
    public java.util.Enumeration enumerateShopilaSupplier()
    {
        return _shopilaSupplierList.elements();
    } //-- java.util.Enumeration enumerateShopilaSupplier() 

    /**
     * Method getShopilaSupplier
     * 
     * 
     * 
     * @param index
     * @return ShopilaSupplier
     */
    public com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier getShopilaSupplier(int index)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _shopilaSupplierList.size())) {
            throw new IndexOutOfBoundsException("getShopilaSupplier: Index value '"+index+"' not in range [0.."+_shopilaSupplierList.size()+ "]");
        }
        
        return (com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) _shopilaSupplierList.elementAt(index);
    } //-- com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier getShopilaSupplier(int) 

    /**
     * Method getShopilaSupplier
     * 
     * 
     * 
     * @return ShopilaSupplier
     */
    public com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier[] getShopilaSupplier()
    {
        int size = _shopilaSupplierList.size();
        com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier[] mArray = new com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier[size];
        for (int index = 0; index < size; index++) {
            mArray[index] = (com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) _shopilaSupplierList.elementAt(index);
        }
        return mArray;
    } //-- com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier[] getShopilaSupplier() 

    /**
     * Method getShopilaSupplierCount
     * 
     * 
     * 
     * @return int
     */
    public int getShopilaSupplierCount()
    {
        return _shopilaSupplierList.size();
    } //-- int getShopilaSupplierCount() 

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
     * Method removeAllShopilaSupplier
     * 
     */
    public void removeAllShopilaSupplier()
    {
        _shopilaSupplierList.removeAllElements();
    } //-- void removeAllShopilaSupplier() 

    /**
     * Method removeShopilaSupplier
     * 
     * 
     * 
     * @param index
     * @return ShopilaSupplier
     */
    public com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier removeShopilaSupplier(int index)
    {
        java.lang.Object obj = _shopilaSupplierList.elementAt(index);
        _shopilaSupplierList.removeElementAt(index);
        return (com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) obj;
    } //-- com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier removeShopilaSupplier(int) 

    /**
     * Method setShopilaSupplier
     * 
     * 
     * 
     * @param index
     * @param vShopilaSupplier
     */
    public void setShopilaSupplier(int index, com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier vShopilaSupplier)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _shopilaSupplierList.size())) {
            throw new IndexOutOfBoundsException("setShopilaSupplier: Index value '"+index+"' not in range [0.."+_shopilaSupplierList.size()+ "]");
        }
        _shopilaSupplierList.setElementAt(vShopilaSupplier, index);
    } //-- void setShopilaSupplier(int, com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) 

    /**
     * Method setShopilaSupplier
     * 
     * 
     * 
     * @param shopilaSupplierArray
     */
    public void setShopilaSupplier(com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier[] shopilaSupplierArray)
    {
        //-- copy array
        _shopilaSupplierList.removeAllElements();
        for (int i = 0; i < shopilaSupplierArray.length; i++) {
            _shopilaSupplierList.addElement(shopilaSupplierArray[i]);
        }
    } //-- void setShopilaSupplier(com.shopila.ebusiness.bindings.suppliers.ShopilaSupplier) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return SuppliersType
     */
    public static com.shopila.ebusiness.bindings.suppliers.SuppliersType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.suppliers.SuppliersType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.suppliers.SuppliersType.class, reader);
    } //-- com.shopila.ebusiness.bindings.suppliers.SuppliersType unmarshal(java.io.Reader) 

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
