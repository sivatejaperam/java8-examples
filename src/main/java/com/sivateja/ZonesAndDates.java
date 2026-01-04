package com.sivateja;

//instant : Object representing a point in time
// ZonedDateTime : Object Representing a date and time with a time zone
// ZoneId : Used to convert between Instant and localDateTime either a fixed offset or a geographical region

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.Locale;

public class ZonesAndDates {

    public static void main(String[] args) {

        // list of zone ids
//        for(String zoneId : ZoneId.getAvailableZoneIds()) {
//            System.out.println("Zone id: " + zoneId);
//            ZoneId zoneId1 = ZoneId.of(zoneId);
//
//            String zoneIdDisplayName = zoneId1.getDisplayName(TextStyle.FULL, Locale.US);
//            System.out.println("Zone display name: " + zoneIdDisplayName);
//        }

        ZoneId zoneId = ZoneId.of("US/Pacific");
        LocalDateTime ldt = LocalDateTime.now();
        ZonedDateTime zdt1 = ZonedDateTime.of(ldt, zoneId);
        System.out.println("zdt1  :: " + zdt1);

        ZonedDateTime zdt2 = ldt.atZone(zoneId);
        ZonedDateTime zdt3 = ZonedDateTime.now();
        System.out.println("zdt2  :: " + zdt2);
        System.out.println("zdt3  :: " + zdt3);
    }
}
