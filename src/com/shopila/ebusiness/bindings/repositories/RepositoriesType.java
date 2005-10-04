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
import java.util.Enumeration;
import java.util.Vector;
import org.exolab.castor.xml.MarshalException;
import org.exolab.castor.xml.Marshaller;
import org.exolab.castor.xml.Unmarshaller;
import org.exolab.castor.xml.ValidationException;
import org.xml.sax.ContentHandler;

/**
 * Class RepositoriesType.
 * 
 * @version $Revision$ $Date$
 */
public class RepositoriesType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _shopilaRepositoryList
     */
    private java.util.Vector _shopilaRepositoryList;


      //----------------/
     //- Constructors -/
    //----------------/

    public RepositoriesType() 
     {
        super();
        _shopilaRepositoryList = new Vector();
    } //-- com.shopila.ebusiness.bindings.repositories.RepositoriesType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Method addShopilaRepository
     * 
     * 
     * 
     * @param vShopilaRepository
     */
    public void addShopilaRepository(com.shopila.ebusiness.bindings.repositories.ShopilaRepository vShopilaRepository)
        throws java.lang.IndexOutOfBoundsException
    {
        _shopilaRepositoryList.addElement(vShopilaRepository);
    } //-- void addShopilaRepository(com.shopila.ebusiness.bindings.repositories.ShopilaRepository) 

    /**
     * Method addShopilaRepository
     * 
     * 
     * 
     * @param index
     * @param vShopilaRepository
     */
    public void addShopilaRepository(int index, com.shopila.ebusiness.bindings.repositories.ShopilaRepository vShopilaRepository)
        throws java.lang.IndexOutOfBoundsException
    {
        _shopilaRepositoryList.insertElementAt(vShopilaRepository, index);
    } //-- void addShopilaRepository(int, com.shopila.ebusiness.bindings.repositories.ShopilaRepository) 

    /**
     * Method enumerateShopilaRepository
     * 
     * 
     * 
     * @return Enumeration
     */
    public java.util.Enumeration enumerateShopilaRepository()
    {
        return _shopilaRepositoryList.elements();
    } //-- java.util.Enumeration enumerateShopilaRepository() 

    /**
     * Method getShopilaRepository
     * 
     * 
     * 
     * @param index
     * @return ShopilaRepository
     */
    public com.shopila.ebusiness.bindings.repositories.ShopilaRepository getShopilaRepository(int index)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _shopilaRepositoryList.size())) {
            throw new IndexOutOfBoundsException("getShopilaRepository: Index value '"+index+"' not in range [0.."+_shopilaRepositoryList.size()+ "]");
        }
        
        return (com.shopila.ebusiness.bindings.repositories.ShopilaRepository) _shopilaRepositoryList.elementAt(index);
    } //-- com.shopila.ebusiness.bindings.repositories.ShopilaRepository getShopilaRepository(int) 

    /**
     * Method getShopilaRepository
     * 
     * 
     * 
     * @return ShopilaRepository
     */
    public com.shopila.ebusiness.bindings.repositories.ShopilaRepository[] getShopilaRepository()
    {
        int size = _shopilaRepositoryList.size();
        com.shopila.ebusiness.bindings.repositories.ShopilaRepository[] mArray = new com.shopila.ebusiness.bindings.repositories.ShopilaRepository[size];
        for (int index = 0; index < size; index++) {
            mArray[index] = (com.shopila.ebusiness.bindings.repositories.ShopilaRepository) _shopilaRepositoryList.elementAt(index);
        }
        return mArray;
    } //-- com.shopila.ebusiness.bindings.repositories.ShopilaRepository[] getShopilaRepository() 

    /**
     * Method getShopilaRepositoryCount
     * 
     * 
     * 
     * @return int
     */
    public int getShopilaRepositoryCount()
    {
        return _shopilaRepositoryList.size();
    } //-- int getShopilaRepositoryCount() 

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
     * Method removeAllShopilaRepository
     * 
     */
    public void removeAllShopilaRepository()
    {
        _shopilaRepositoryList.removeAllElements();
    } //-- void removeAllShopilaRepository() 

    /**
     * Method removeShopilaRepository
     * 
     * 
     * 
     * @param index
     * @return ShopilaRepository
     */
    public com.shopila.ebusiness.bindings.repositories.ShopilaRepository removeShopilaRepository(int index)
    {
        java.lang.Object obj = _shopilaRepositoryList.elementAt(index);
        _shopilaRepositoryList.removeElementAt(index);
        return (com.shopila.ebusiness.bindings.repositories.ShopilaRepository) obj;
    } //-- com.shopila.ebusiness.bindings.repositories.ShopilaRepository removeShopilaRepository(int) 

    /**
     * Method setShopilaRepository
     * 
     * 
     * 
     * @param index
     * @param vShopilaRepository
     */
    public void setShopilaRepository(int index, com.shopila.ebusiness.bindings.repositories.ShopilaRepository vShopilaRepository)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _shopilaRepositoryList.size())) {
            throw new IndexOutOfBoundsException("setShopilaRepository: Index value '"+index+"' not in range [0.."+_shopilaRepositoryList.size()+ "]");
        }
        _shopilaRepositoryList.setElementAt(vShopilaRepository, index);
    } //-- void setShopilaRepository(int, com.shopila.ebusiness.bindings.repositories.ShopilaRepository) 

    /**
     * Method setShopilaRepository
     * 
     * 
     * 
     * @param shopilaRepositoryArray
     */
    public void setShopilaRepository(com.shopila.ebusiness.bindings.repositories.ShopilaRepository[] shopilaRepositoryArray)
    {
        //-- copy array
        _shopilaRepositoryList.removeAllElements();
        for (int i = 0; i < shopilaRepositoryArray.length; i++) {
            _shopilaRepositoryList.addElement(shopilaRepositoryArray[i]);
        }
    } //-- void setShopilaRepository(com.shopila.ebusiness.bindings.repositories.ShopilaRepository) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return RepositoriesType
     */
    public static com.shopila.ebusiness.bindings.repositories.RepositoriesType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.repositories.RepositoriesType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.repositories.RepositoriesType.class, reader);
    } //-- com.shopila.ebusiness.bindings.repositories.RepositoriesType unmarshal(java.io.Reader) 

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
