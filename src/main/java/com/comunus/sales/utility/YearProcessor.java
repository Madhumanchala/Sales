//package com.comunus.sales.utility;
//import org.json.JSONArray;
//import java.time.LocalDate;
//import java.util.Arrays;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.logging.Logger;
//
//public class YearProcessor {
//
//    private static final Logger log = Logger.getLogger(YearProcessor.class.getName());
//
//    public static void main(String[] args) {
//        // Example year array, you should assign the 'year' variable as required
//        String[] year = {"1995-1998", "2000-2003", "2010-2015"};
//
//        // Convert year array to a List if it's not null
//        List<String> originalYears = year != null ? Arrays.asList(year) : new ArrayList<>();
//        log.info("Original year arrays: " + originalYears);
//
//        // Convert the List to a JSONArray
//        JSONArray arry = new JSONArray(originalYears);
//        log.info("Arrays are: " + arry);
//
//        // Initialize variables to track the smallest and largest year
//        int smallestYear = Integer.MAX_VALUE;
//        int largestYear = Integer.MIN_VALUE;
//
//        // Iterate over each year range string
//        for (String s : originalYears) {
//            String[] parts = s.split("-");
//
//            // Log the split year range
//            log.info("Splitting year ============= " + Arrays.toString(parts));
//
//            // Parse the start and end years
//            int startYear = Integer.parseInt(parts[0]);
//            int endYear = Integer.parseInt(parts[1]);
//
//            // Adjust the end year by adding 2000 (assumed from original code logic)
//            endYear = 2000 + endYear;  // This part may need clarification, I left it as it was in the original code
//            log.info("End year adjusted: " + endYear);
//
//            // Update smallest and largest year
//            if (startYear < smallestYear) {
//                smallestYear = startYear;
//            }
//            if (endYear > largestYear) {
//                largestYear = endYear;
//            }
//        }
//
//        // Log the smallest and largest year
//        log.info("Smallest Year: " + smallestYear);
//        log.info("Largest Year: " + largestYear);
//
//        // Generate LocalDate range for the start and end year
//        LocalDate startDate = LocalDate.of(smallestYear, 1, 1);
//        LocalDate endDate = LocalDate.of(largestYear, 12, 31); // Changed from March 31st to December 31st
//
//        // Output the start and end dates
//        log.info("Start Date: " + startDate);
//        log.info("End Date: " + endDate);
//    }
//}
