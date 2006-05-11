/*
 * @(#)LoggerManager.java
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
 * wpa014           Nov 18, 2004      LIBff35168          Format to Coding Motorola Standard
 */
package com.shopila.global.logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.LogManager;
import java.util.logging.Logger;


/**
 * A logger manager. <pre> CLASS: Describe a class that represents a logger manager, the default  log manager of the whole application. RESPONSIBILITIES: 1) prints log manager info into the console. COLABORATORS: N/A USAGE: It's possible to get an instance of the class as follow: <code> new LoggerManager(...) </code>
 */
public class LoggerManager
{

    /**
     * A constant that represents the log properties
     */
    private final String LOG_PROPERTIES = "com.motorola.global.logger.logging.properties";

    /**
     * singleton is the single instance of this class.
     */
    private static LoggerManager singleton = null;

    /**
     * log is the default LogManager of the whole application. The JDK1.4 version is the used
     * version.
     */
    private LogManager log;

    /**
     * Private constructor only used by the singleton instance.
     */
    private LoggerManager()
    {

        log = LogManager.getLogManager();

        /*try {
           // log.readConfiguration(getDefaultProperties());
        } catch (SecurityException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (IOException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
*/
    }

    /**
     * Get an instance of the LoggerManager. It's the main point access to this class.
     * 
     * @return LoggerManager singleton of this class.
     */
    public static synchronized LoggerManager getInstance()
    {
        if (singleton == null)
        {
            singleton = new LoggerManager();
        }

        return singleton;

    }

    /**
     * Method that get the default properties.
     * 
     * @return A stream containing the properties

    private InputStream getDefaultProperties()
    {
        return PropertiesLoader.getInstance().loadPropertiesInputStream(LOG_PROPERTIES);
    }
     */
    /**
     * @return The default LogManager of this logger.
     */
    public LogManager getLogManager()
    {
        return log;
    }

    /**
     * @return Enumeration that contains the logger names registered in the LoggerManager.
     */
    public Enumeration getLoggerNames()
    {
        return log.getLoggerNames();
    }

    /**
     * Get a logger.
     * 
     * @param loggerName The name of the logger.
     * @return the logger of the specified name, from global if not yet defined.
     */
    public Logger getLogger(String loggerName)
    {

        Logger logger = log.getLogger(loggerName);

        if (logger == null)
        {
            logger = Logger.getLogger(loggerName);
            log.addLogger(logger);
        }

        return log.getLogger(loggerName);

    }

    /**
     * Method that prints log manager info into the console.
     */
    public void printLogManagerInfoConsole()
    {

        // Get all defined loggers
        Enumeration names = log.getLoggerNames();

        System.out.println("***Begin Logger Information");

        // For each logger: show name, level, handlers etc.
        while (names.hasMoreElements())
        {
            String loggername = (String) names.nextElement();
            Logger logger = log.getLogger(loggername);
            System.out.println("-----------------------");
            System.out.println("Logger name: >" + logger.getName() + "<");
            System.out.println("Logger level: " + logger.getLevel());

            // See if a filter is defined
            if (logger.getFilter() != null)
            {
                System.out.println("Using a filter");
            }
            else
            {
                System.out.println("No filter used");
            }

            // For each handler: show formatter, level, etc.
            Handler[] h = logger.getHandlers();
            if (h.length == 0)
            {
                System.out.println("No handlers defined");
            }

            for (int i = 0; i < h.length; i++)
            {

                if (i == 0)
                {
                    System.out.println("Handlers:");
                }

                Formatter f = h[i].getFormatter();
                
                System.out.println(h[i].getClass().getName());
                System.out.println("  using formatter: " + f.getClass().getName());
                System.out.println("  using level: " + h[i].getLevel());
                
                if (h[i].getFilter() != null)
                {
                    System.out.println("  using a filter");
                }
                else
                {
                    System.out.println("  no filter");
                }
                
            }

            // See if a parent exists
            Logger parent = logger.getParent();
            
            if (parent != null)
            {
                System.out.println("Parent: >" + parent.getName() + "<");
            }
            else
            {
                System.out.println("No parent");
            }
        }
        
        System.out.println("*** End Logger Information");
        
    }
    
}