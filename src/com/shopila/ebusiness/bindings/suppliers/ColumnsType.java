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
 * Class ColumnsType.
 * 
 * @version $Revision$ $Date$
 */
public class ColumnsType implements java.io.Serializable {


      //--------------------------/
     //- Class/Member Variables -/
    //--------------------------/

    /**
     * Field _columnList
     */
    private java.util.Vector _columnList;


      //----------------/
     //- Constructors -/
    //----------------/

    public ColumnsType() 
     {
        super();
        _columnList = new Vector();
    } //-- com.shopila.ebusiness.bindings.suppliers.ColumnsType()


      //-----------/
     //- Methods -/
    //-----------/

    /**
     * Method addColumn
     * 
     * 
     * 
     * @param vColumn
     */
    public void addColumn(com.shopila.ebusiness.bindings.suppliers.Column vColumn)
        throws java.lang.IndexOutOfBoundsException
    {
        _columnList.addElement(vColumn);
    } //-- void addColumn(com.shopila.ebusiness.bindings.suppliers.Column) 

    /**
     * Method addColumn
     * 
     * 
     * 
     * @param index
     * @param vColumn
     */
    public void addColumn(int index, com.shopila.ebusiness.bindings.suppliers.Column vColumn)
        throws java.lang.IndexOutOfBoundsException
    {
        _columnList.insertElementAt(vColumn, index);
    } //-- void addColumn(int, com.shopila.ebusiness.bindings.suppliers.Column) 

    /**
     * Method enumerateColumn
     * 
     * 
     * 
     * @return Enumeration
     */
    public java.util.Enumeration enumerateColumn()
    {
        return _columnList.elements();
    } //-- java.util.Enumeration enumerateColumn() 

    /**
     * Method getColumn
     * 
     * 
     * 
     * @param index
     * @return Column
     */
    public com.shopila.ebusiness.bindings.suppliers.Column getColumn(int index)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _columnList.size())) {
            throw new IndexOutOfBoundsException("getColumn: Index value '"+index+"' not in range [0.."+_columnList.size()+ "]");
        }
        
        return (com.shopila.ebusiness.bindings.suppliers.Column) _columnList.elementAt(index);
    } //-- com.shopila.ebusiness.bindings.suppliers.Column getColumn(int) 

    /**
     * Method getColumn
     * 
     * 
     * 
     * @return Column
     */
    public com.shopila.ebusiness.bindings.suppliers.Column[] getColumn()
    {
        int size = _columnList.size();
        com.shopila.ebusiness.bindings.suppliers.Column[] mArray = new com.shopila.ebusiness.bindings.suppliers.Column[size];
        for (int index = 0; index < size; index++) {
            mArray[index] = (com.shopila.ebusiness.bindings.suppliers.Column) _columnList.elementAt(index);
        }
        return mArray;
    } //-- com.shopila.ebusiness.bindings.suppliers.Column[] getColumn() 

    /**
     * Method getColumnCount
     * 
     * 
     * 
     * @return int
     */
    public int getColumnCount()
    {
        return _columnList.size();
    } //-- int getColumnCount() 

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
     * Method removeAllColumn
     * 
     */
    public void removeAllColumn()
    {
        _columnList.removeAllElements();
    } //-- void removeAllColumn() 

    /**
     * Method removeColumn
     * 
     * 
     * 
     * @param index
     * @return Column
     */
    public com.shopila.ebusiness.bindings.suppliers.Column removeColumn(int index)
    {
        java.lang.Object obj = _columnList.elementAt(index);
        _columnList.removeElementAt(index);
        return (com.shopila.ebusiness.bindings.suppliers.Column) obj;
    } //-- com.shopila.ebusiness.bindings.suppliers.Column removeColumn(int) 

    /**
     * Method setColumn
     * 
     * 
     * 
     * @param index
     * @param vColumn
     */
    public void setColumn(int index, com.shopila.ebusiness.bindings.suppliers.Column vColumn)
        throws java.lang.IndexOutOfBoundsException
    {
        //-- check bounds for index
        if ((index < 0) || (index > _columnList.size())) {
            throw new IndexOutOfBoundsException("setColumn: Index value '"+index+"' not in range [0.."+_columnList.size()+ "]");
        }
        _columnList.setElementAt(vColumn, index);
    } //-- void setColumn(int, com.shopila.ebusiness.bindings.suppliers.Column) 

    /**
     * Method setColumn
     * 
     * 
     * 
     * @param columnArray
     */
    public void setColumn(com.shopila.ebusiness.bindings.suppliers.Column[] columnArray)
    {
        //-- copy array
        _columnList.removeAllElements();
        for (int i = 0; i < columnArray.length; i++) {
            _columnList.addElement(columnArray[i]);
        }
    } //-- void setColumn(com.shopila.ebusiness.bindings.suppliers.Column) 

    /**
     * Method unmarshal
     * 
     * 
     * 
     * @param reader
     * @return ColumnsType
     */
    public static com.shopila.ebusiness.bindings.suppliers.ColumnsType unmarshal(java.io.Reader reader)
        throws org.exolab.castor.xml.MarshalException, org.exolab.castor.xml.ValidationException
    {
        return (com.shopila.ebusiness.bindings.suppliers.ColumnsType) Unmarshaller.unmarshal(com.shopila.ebusiness.bindings.suppliers.ColumnsType.class, reader);
    } //-- com.shopila.ebusiness.bindings.suppliers.ColumnsType unmarshal(java.io.Reader) 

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
