package com.comunus.sales.controller;
import java.time.LocalDate;

public class FinancialYearUtil {

    public static String getCurrentFinancialYear() {
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        int month = today.getMonthValue();

        // Determine the start and end year of the financial year
        int startYear = month < 4 ? year - 1 : year;
        int endYear = startYear + 1;

        // Return the financial year in "YYYY-YY" format
        return startYear + "-" + (String.valueOf(endYear).substring(2));
    }

    public static void main(String[] args) {
        System.out.println(getCurrentFinancialYear()); // Output example: 2024-25
    }
}
