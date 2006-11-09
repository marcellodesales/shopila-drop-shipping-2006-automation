/*
 * @(#)JarFileContentsLoader.java
 *
 * (c) COPYRIGHT 1998-1999 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPIETARY
 * MOTOROLA Advanced Technology and Software Operations
 *
 * REVISION HISTORY:
 * Author           Date            CR Number           Brief Description
 * -------------- ---------- ----------------- ------------------------------
 * wmj011           18/07/2004      LIBff35168          Initial creation
 * wja026           18/07/2004      LIBff35168          Initial creation
 * wpa014           17/11/2004      LIBff35168          Format to Coding Motorola Standard
 */
package com.shopila.global.filemanager.jar;

import java.io.IOException;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * A Jar file contents loader.
 * 
 * <pre>
 * CLASS:
 * Read the contents of a .jar file.
 *
 * RESPONSIBILITIES:
 * 1) Get the entries of the jar file.
 *
 * COLABORATORS:
 * N/A
 * 
 * USAGE:
 * It's possible to get an instance of the class as follow:
 * <code> new JarFileContentsLoader(jarFilePath) </code> where jarFilePath
 * is a jar file path.
 */
public class JarFileContentsLoader
{

    /**
     * jarFilePath is the path to the Jar file.
     */
    private String jarFilePath;

    /**
     * jarFile is the Jar file wrapper class.
     */
    private JarFile jarFile;

    /**
     * @param jarFilePath
     * @throws IOException
     */
    public JarFileContentsLoader(String jarFilePath) throws IOException
    {
        this.jarFilePath = jarFilePath;
        this.jarFile = new JarFile(jarFilePath);
    }

    /**
     * Get a list with the entries available in a .jar file.
     * 
     * @return The entries of the jar file.
     */
    public List getEntriesString()
    {
        List list = new LinkedList();

        Enumeration en = jarFile.entries();

        while (en.hasMoreElements()) {
            list.add(((JarEntry) en.nextElement()).getName());
        }

        return list;
    }

    /**
     * @return the list with java entries.
     */
    public List getJavaClassEntries()
    {
        List list = new LinkedList();

        Enumeration en = jarFile.entries();

        while (en.hasMoreElements())
        {
            String element = ((JarEntry) en.nextElement()).getName();

            if (this.isClassEntry(element))
            {
                list.add("#" + this.getPackageRepresentation(element));
            }

        }

        return list;

    }

    /**
     * Get a package representation from a file representation.
     * 
     * @param entry It is on the format com/package/subpackage/myclas.class.
     * @return The java class representation of a given entry. The representation is
     * com.package.subpackage.myclass
     */
    private String getPackageRepresentation(String entry)
    {
        entry = entry.substring(0, entry.indexOf('.'));
        return entry.replace('/', '.');
    }

    /**
     * Verify if the entry is a valid class name.
     * 
     * @param entry It is the jar entry string.
     * @return True if the the given entry is a class file, false otherwise.
     */
    private boolean isClassEntry(String entry)
    {
        return entry.indexOf(".class") != -1;
    }

    /**
     * Main method for the class.
     * 
     * @param args The name of a .jar file.
     * @throws IOException
     */
    public static void main(String[] args) throws IOException
    {
        JarFileContentsLoader loader = new JarFileContentsLoader(args[0]);

        List entries = loader.getJavaClassEntries();

        Iterator iterator = entries.iterator();

        while (iterator.hasNext())
        {
            String element = (String) iterator.next();
            System.out.println(element);
        }

    }
}