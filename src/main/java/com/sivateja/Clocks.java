package com.sivateja;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

/**
 * Clock: Abstract class that provided access to instant date and time using a timezone
 *
 */
public class Clocks {
    public static void main(String[] args) {
        Clock clock = Clock.systemDefaultZone();
        System.out.println(clock);
        Instant instant = clock.instant();
        System.out.println(instant);

        Clock clock1 = Clock.systemUTC();
        Instant instant1 = clock1.instant();
        System.out.println(instant1);

        Clock clock2 = Clock.offset(clock, Duration.ofHours(5));
        Instant instant2 = clock2.instant();
        System.out.println(instant2);
    }
}
