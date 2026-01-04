package com.sivateja;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

/**
 * Thread safe
 * Easy compare to older Date API
 * defined in java.time package
 * LocalDate :
 * LocalTime :
 * LocalDateTime :
 *
 */
public class DateAndTimeExamples {

    public static void main(String[] args) {
        creatingDates();
        comparingDates();
        formattingDates();
        period();
        duration();
        alteringDateAndTimes();
        convertingTimeZones();
        convertingOldDateObjectToLocalDateTimeAPI();

    }

    private static void creatingDates() {
        //date
        LocalDate ld1 = LocalDate.now();
        LocalDate ld2 = LocalDate.of(2014, 3, 17);
        LocalDate ld3 = LocalDate.of(2022, Month.DECEMBER, 25);

        System.out.println(ld1);
        System.out.println(ld2);
        System.out.println(ld3);

        // invalid date
        //LocalDate invalidDate = LocalDate.of(2022, 13, 1);

        //times
        LocalTime lt1 = LocalTime.now();
        LocalTime lt2 = LocalTime.of(10, 5);

        System.out.println(lt1);
        System.out.println(lt2);

        // datetime
        LocalDateTime ldt1 = LocalDateTime.now();
        LocalDateTime ldt2 = LocalDateTime.of(2022, 2, 1, 2,1);
        LocalDateTime ldt3 = LocalDateTime.of(ld1, lt1);

        System.out.println(ldt1);
        System.out.println(ldt2);
        System.out.println(ldt3);

        // Monthday
        MonthDay monthDay = MonthDay.of(7, 8);
        LocalDate newLocalDate = monthDay.atYear(2022);
        System.out.println("new Local DAte " + newLocalDate);

        // yearmonth
        YearMonth yearMonth = YearMonth.now();
        LocalDate yearmothLocalDate = yearMonth.atDay(2);
        System.out.println("Year month date" + yearmothLocalDate);
    }


    public static void comparingDates(){
        LocalDateTime ldt1 = LocalDateTime.now();
        LocalDateTime ldt2 = LocalDateTime.of(2022, 2, 1, 2,1);

        System.out.println(ldt1.compareTo(ldt2));
        System.out.println("is After: " + ldt1.isAfter(ldt2));
        System.out.println("is Before : " + ldt1.isBefore(ldt2));
        System.out.println("is Equal: " + ldt1.equals(ldt2));

    }

    /**
     * Y - Year of era
     * D - Day of the year
     * d - Day of the month
     * M - Month of the year
     * h - Clock hour am/pm
     * H - hour of the day
     * m - minuite of hour
     * s - Second of minuite
     * z - time zone name
     * Z - Zone offset
     */
    public static void formattingDates(){
        LocalDateTime ldt1 = LocalDateTime.now();
        String formattedDate1 = DateTimeFormatter.ISO_LOCAL_DATE.format(ldt1);
        System.out.println("formattedDate1 : " +formattedDate1);

        String fromattedDate2 = DateTimeFormatter.BASIC_ISO_DATE.format(ldt1);
        System.out.println("fromattedDate2 : " +fromattedDate2);

        String formattedDate3 = DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(ldt1);
        System.out.println("formattedDate3 : " +formattedDate3);

        String fromattedDate4 = DateTimeFormatter.ISO_LOCAL_TIME.format(ldt1);
        System.out.println("fromattedDate4 : " +fromattedDate4);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        String formattedDate5 = dtf.format(ldt1);
        System.out.println("formattedDate5 : " +formattedDate5);

        String formattedDate6 = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).format(ldt1);
        System.out.println("formattedDate6 : " +formattedDate6);

    }

    public static void period(){
        Period p1 = Period.of(1,1,1);
        System.out.println("p1 :" + p1);

        Period p2 = Period.ofDays(100);
        System.out.println("p2 :" + p2);

        LocalDate ld1 = LocalDate.of(2022, 3, 1);
        LocalDate ld2 = LocalDate.now();
        Period p3 = Period.between(ld1, ld2);
        System.out.println("p3 :" + p3);
        System.out.println(p3.getDays());

        long numberOfDaysBetween = ChronoUnit.DAYS.between(ld1, ld2);
        System.out.println(numberOfDaysBetween);

    }

    private static void duration() {
        Duration d1 = Duration.of(1, ChronoUnit.DAYS);
        System.out.println("d1 :" + d1);

        Duration d2 = Duration.ofHours(5);
        System.out.println("d2 :" + d2);
        Duration d3 = Duration.ofDays(1);
        System.out.println("d3 :" + d3);

        LocalTime lt1 = LocalTime.now();
        LocalTime lt2 = LocalTime.of(20, 5);
        Duration d4 = Duration.between(lt1, lt2);
        System.out.println("duration :" + d4);
    }

    private static void alteringDateAndTimes(){
        LocalDateTime ldt1 = LocalDateTime.now();
        System.out.println("ldt1 :" + ldt1);

        // Plus and minus methods
        LocalDateTime ldt2 = ldt1.plusDays(7);
        System.out.println("ldt2 :" + ldt2);

        LocalDateTime ldt3 = ldt2.plusMinutes(5);
        System.out.println("ldt3 :" + ldt3);

        LocalDateTime ldt3a = ldt1.plus(Period.ofWeeks(1));
        System.out.println("ldt3a :" + ldt3a);

        LocalDateTime ldt3b = ldt1.minus(Duration.ofHours(12));
        System.out.println("ldt3b :" + ldt3b);


        // With Methods
        LocalDateTime ldt4 = ldt1.withMonth(9);
        System.out.println("ldt4 :" + ldt4);

    }

    public static void convertingTimeZones(){
        LocalDateTime ldt1 = LocalDateTime.now();
        Instant instant = ldt1.atZone(ZoneId.systemDefault()).toInstant();
        ZonedDateTime zonedDateTime = instant.atZone(ZoneId.of("America/Los_Angeles"));
        LocalDateTime ldt2 = zonedDateTime.toLocalDateTime();
        System.out.println("ldt2 :" + ldt2);
    }

    public static void convertingOldDateObjectToLocalDateTimeAPI(){
        Date date = new Date(2022, 5, 10);
        LocalDateTime ldt = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println("ldt :" + ldt);

        Calendar calendar = Calendar.getInstance();
        LocalDateTime lt2 = calendar.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println("lt2 :" + lt2);
    }


}
