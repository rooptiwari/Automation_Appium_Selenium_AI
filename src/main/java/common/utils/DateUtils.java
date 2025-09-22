package common.utils;

import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.*;

public class DateUtils {

    private static final String dateFormat_YYYYMMDD = "yyyy-MM-dd";
    private static final TimeZone timeZone = TimeZone.getTimeZone("UTC");

    public static String getTodayDateInString() throws ParseException {
        LocalDate date = LocalDate.now(ZoneOffset.UTC);
        SimpleDateFormat dtFormat = new SimpleDateFormat(dateFormat_YYYYMMDD);
        dtFormat.setTimeZone(timeZone);
        return (dtFormat.format((dtFormat.parse(String.valueOf(date)))));
    }

    public static String getDate(int noOfDays, String dateFormatPattern) {
        String selectedDate;
        SimpleDateFormat dmyFormat = new SimpleDateFormat(dateFormatPattern);
        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE, noOfDays);
        date = cal.getTime();
        selectedDate = dmyFormat.format(date);
        return selectedDate;
    }

    public static String getTodayDate(String dateFormatPattern) {
        return getDate(0, dateFormatPattern);
    }

    public static Date convertStringToDate(String date, String dateFormat) {
        SimpleDateFormat dtFormat = new SimpleDateFormat(dateFormat);
        dtFormat.setTimeZone(timeZone);
        Date returnDate = null;
        try {
            returnDate = StringUtils.isNotBlank(date) ? dtFormat.parse(date) : null;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return returnDate;
    }

    public static Date addMonthToDate(Date date, int noOfMonths) {
        Calendar cal = Calendar.getInstance(timeZone);
        cal.setTime(date);
        cal.add(Calendar.MONTH, noOfMonths);
        return cal.getTime();
    }

    public static boolean isSameDate(Date d1, Date d2) {
        Calendar date1 = Calendar.getInstance(timeZone);
        Calendar date2 = Calendar.getInstance(timeZone);
        date1.setTime(d1);
        date2.setTime(d2);
        try {
            if (date1 != null && date2 != null) {
                if (date1.get(Calendar.MONTH) == date2.get(Calendar.MONTH)
                        && date1.get(Calendar.DAY_OF_MONTH) == date2.get(Calendar.DAY_OF_MONTH)
                        && date1.get(Calendar.YEAR) == date2.get(Calendar.YEAR)) {
                    return true;

                } else {
                    return false;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static Date convertStringToDateFormat(String date) {
        return convertStringToDate(date, dateFormat_YYYYMMDD);
    }

    public static boolean compareDates(String dt1, String dt2) {
        Date d1 = convertStringToDate(dt1, dateFormat_YYYYMMDD);
        Date d2 = convertStringToDate(dt2, dateFormat_YYYYMMDD);
        Calendar date1 = Calendar.getInstance(timeZone);
        Calendar date2 = Calendar.getInstance(timeZone);
        date1.setTime(d1);
        date2.setTime(d2);
        try {
            if (date1 != null && date2 != null) {
                if(date1.after(date2)){
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Method to add days, months and years to the current date and return date in map as day, month and year
     *
     * @param addDays int number of days to add
     * @param addMonths int number of months to add
     * @param addYears int number of years to add
     * @return Map<String, String> with keys as day, month, year
     */
    public static Map<String, String> addToDate(int addDays, int addMonths, int addYears) {
        Calendar calendar = Calendar.getInstance(); // current date

        calendar.add(Calendar.DAY_OF_MONTH, addDays);
        calendar.add(Calendar.MONTH, addMonths);
        calendar.add(Calendar.YEAR, addYears);

        SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
        SimpleDateFormat monthFormat = new SimpleDateFormat("MMMM");
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

        Map<String, String> dateMap = new HashMap<>();
        dateMap.put("day", dayFormat.format(calendar.getTime()));
        dateMap.put("month", monthFormat.format(calendar.getTime()));
        dateMap.put("year", yearFormat.format(calendar.getTime()));

        return dateMap;
    }

    private static long getMillis(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(dateStr);
            return date.getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static long getRandomMillis(long startMillis, long endMillis) {
        Random random = new Random();
        return startMillis + (long) (random.nextDouble() * (endMillis - startMillis));
    }

    public static String getRandomDate() {
        long startMillis = getMillis("1990-06-22");
        long endMillis = System.currentTimeMillis();

        long randomMillis = getRandomMillis(startMillis, endMillis);

        Date randomDate = new Date(randomMillis);

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
        return sdf.format(randomDate);
    }

    public static String getFormattedDateBeforeDays(int daysBefore) {
        SimpleDateFormat formatter = new SimpleDateFormat("MMM d, yyyy", Locale.ENGLISH);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -daysBefore);
        Date dateBefore = calendar.getTime();
        return formatter.format(dateBefore);
    }

    public static String getFormattedDateWithOffset(int offsetInDays) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, offsetInDays);
        Date date = calendar.getTime();
        return new SimpleDateFormat("d MMMM, yyyy", Locale.ENGLISH).format(date);  // e.g., "9 June, 2025"
    }

}
