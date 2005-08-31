/*
 * @(#)DateUtils.java
 *
 * (c) COPYRIGHT 2004 MOTOROLA INC.
 * MOTOROLA CONFIDENTIAL PROPRIETARY
 * Template ID: ZBR05-STD-04-1940    Version: 01.00
 *
 * REVISION HISTORY:
 * Author    Date           CR Number    Brief Description
 * -------   ------------   ----------   ----------------------------
 * wmj011    Jul 18, 2004   LIBff35168   Initial creation.
 * wja026    Jul 18, 2004   LIBff35168   Initial creation.
 * wpa014    Nov 17, 2004   LIBff35168   Format to Coding Motorola Standard.
 * wps052    Mar 29, 2005   LIBff78036   Created methods: getTimeFormated(Calendar), getDateFormated(Calendar), getCalendar(Date); Removed methods: getFormated(long), getFormated(Calendar, String).
 * qml002    Aug 09, 2005   LIBgg34450   Change getElapsedTime and add TIME_ZONE. 
 */
package com.shopila.global;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Class used to format the date into some formats.
 * 
 * <pre>
 * CLASS:
 * Class used to format the date into some formats.
 *
 * RESPONSIBILITIES:
 * 1) Set numbers into some formated dates.
 *
 * COLABORATORS:
 * N/A
 *
 * USAGE:
 * As the methods and atributes of this class are static, it is not necessary
 * to instantiate a class to use them. You call them in this form:
 * <code>DateUtils.getFormated(...) </code>
 */
public class DateUtils{
    /**
     * Time format.
     */
    public static final String TIME_FORMAT = "HH:mm:ss";
    /**
     * Date format.
     */
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    /**
     * Time zone.
     */
    public static final String TIME_ZONE = "America/Sao_Paulo";
    /**
     * Converts a GregorianCalendar time to String.
     * 
     * @param time It's a calendar instance.
     * @return The string formated time according to DateUtils.TIME_FORMAT.
     */
    public static String getTimeFormated(Calendar time){
        // Create a new time zone.
        TimeZone tz = TimeZone.getTimeZone(TIME_ZONE);
        // Create an instance of Date from the time in milliseconds available on time.
        Date date = new Date(time.getTimeInMillis());
        // Create a formatter for time.
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.TIME_FORMAT);

        // Format according the selected time zone.
        simpleDateFormat.setTimeZone(tz);
        // Return the formated date.
        return simpleDateFormat.format(date);
    }

    /**
     * Converts a GregorianCalendar date to String.
     * 
     * @param date is a Date or GregorianCalendar instance.
     * @return The formated given date according to DateUtils.DATE_FORMAT.
     */
    public static String getDateFormated(Calendar date){
        Date d = new Date(date.getTimeInMillis());
        return new SimpleDateFormat(DateUtils.DATE_FORMAT).format(d);
    }

    /**
     * Converts a String into a GregorianCalendar.
     * 
     * @param date The String representation of the date.
     * @return The converted date.
     * @throws ParseException
     */
    public static GregorianCalendar getCalendar(String date) throws ParseException {
        DateFormat df = new SimpleDateFormat(DATE_FORMAT);
        return DateUtils.getCalendar(df.parse(date));
    }

    /**
     * Converts a Date into a GregorianCalendar.
     * 
     * @param date The date to convert.
     * @return The GregorianCalendar representing the date.
     */
    public static GregorianCalendar getCalendar(Date date){
        GregorianCalendar cal = new GregorianCalendar();
        cal.setTime(date);
        return cal;
    }

    /**
     * Get a formated date.
     * 
     * @param date An instance of Date with the time definition.
     * @param format The format used to parse. EEEEEE, dd 'de' MMMMMM yyyy H:mm:ss
     * @return A formated date.
     */
    public static String getFormated(Date date, String format){
        return new SimpleDateFormat(format).format(date);
    }

    /**
     * Calculates the difference between two dates.
     * 
     * @param startTime The initial time.
     * @param endTime The final time.
     * @return The formated difference time in the following format: HH:mm:ss.
     */
    public static String getElapsedTime(Calendar startTime, Calendar endTime) {

        // Calculate the difference between two dates.
        long num = endTime.getTimeInMillis() - startTime.getTimeInMillis();
        // Transform the difference in a date.
        Date date = new Date(num);
        // Format the difference.
        SimpleDateFormat formatter = new SimpleDateFormat(DateUtils.TIME_FORMAT);
        return (formatter.format(date));
    }
}