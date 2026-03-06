/**
 *  Java program to show date and time.
 */

package com.mycalendar;

import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating an object of Gregorian calendar.
        GregorianCalendar gc = new GregorianCalendar();

        // Printing date and time to console.
        System.out.println("Date: " + gc.get(Calendar.DATE) + "." + (1 + Integer.valueOf(gc.get(Calendar.MONTH))));
        System.out.println("Time: " + gc.get(Calendar.HOUR) + ":" + gc.get(Calendar.MINUTE));

    }
}