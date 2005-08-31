/*
 * @(#)ListFilter.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           Jul 18, 2004      LIBff35168          Initial creation
 * wja026           Jul 18, 2004      LIBff35168          Initial creation
 * wpa014           Nov 17, 2004      LIBff35168          Format to Coding Motorola Standard
 */
package com.shopila.global;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/**
 * Class that represents a filter of a list.
 * 
 * <pre>
 * CLASS:
 * Class that represents a filter of a list. It allows us to search some
 * sequence of characters (token) inside its.
 *
 * RESPONSIBILITIES:
 * 1) Given a token, it´s possible to filter a list that contains it.
 *
 * COLABORATORS:
 * N/A
 *
 * USAGE:
 * As we use the singleton pattern, we can get an instance of the class as follow:
 * <code>ListFilter.getInstance();</code>
 */
public class ListFilter
{
    /**
     * Singleton is the single instance of this class.
     */
    private static ListFilter singleton;
    /**
     * Private constructor only used by the singleton instance.
     */
    private ListFilter() {
        // empty.
    }
    /**
     * Method that returns a single instance of the class
     * 
     * @return The single instance.
     */
    public synchronized static ListFilter getInstance() {
        if (singleton == null){
            singleton = new ListFilter();
        }
        return singleton;
    }

    /**
     * Method that return a filtered list based on the specified token.
     * 
     * @param originalList An array of String.
     * @param token A specified token
     * @return A filtered list based on the specified token
     */
    public String[] getFilteredList(String[] originalList, String token) {
        List<String> filteredSet = new Vector();

        String[] filteredList = null;
        
        for (int i = 0; i < originalList.length; i++){
            if (this.containsToken(originalList[i], token)){
                filteredSet.add(originalList[i]);
            }
        }

        filteredList = new String[filteredSet.size()];
        
        Iterator i = filteredSet.iterator();
        
        int ii = -1;

        while (i.hasNext())
        {
            filteredList[++ii] = (String) i.next();
        }

        return filteredList;
    }

    /**
     * Verify if the string contains a given token.
     * 
     * @param string The string to be analysed.
     * @param token The token required.
     * @return Yes if it contains the token within the string.
     */
    public boolean containsToken(String string, String token)
    {
        return string.toLowerCase().indexOf(token.toLowerCase()) != -1;
    }

    /**
     * Method main.
     * 
     * @param args An array of string with arguments
     */
    public static void main(String[] args)
    {
        String token = "coM.";

        String[] packages = { ".combr", "com.motorola", "motorola.Com", "motorola.cOM.br" };

        String[] filtered = ListFilter.getInstance().getFilteredList(packages, token);

        for (int i = 0; i < filtered.length; i++)
        {
            System.out.println(filtered[i]);
        }
    }
}