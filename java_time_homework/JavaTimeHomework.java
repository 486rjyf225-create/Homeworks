package java_time_homework;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;

public class JavaTimeHomework {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Today's date
        LocalDate today = LocalDate.now();
        System.out.println("1. Today's date: " + today);

        // 2. Parse string to LocalDate
        LocalDate parsedDate = LocalDate.parse("2025-12-31");
        System.out.println("2. Parsed date: " + parsedDate);

        // 3. Calculate age using Period.between
        LocalDate birthDate = LocalDate.parse("2000-06-15");
        Period age = Period.between(birthDate, today);
        System.out.println("3. Age: " + age.getYears() + " years");

        // 4. Input a date and add 100 days
        System.out.print("4. Enter a date (yyyy-MM-dd): ");
        LocalDate inputDate = LocalDate.parse(scanner.nextLine().trim());
        System.out.println("   Date + 100 days: " + inputDate.plusDays(100));

        // 5. Current system time
        LocalTime nowTime = LocalTime.now();
        System.out.println("5. Current system time: " + nowTime);

        // 6. Current time in Tokyo, New York, and Yerevan
        System.out.println("6. Current time in:");
        System.out.println("   Tokyo:    " + ZonedDateTime.now(ZoneId.of("Asia/Tokyo")));
        System.out.println("   New York: " + ZonedDateTime.now(ZoneId.of("America/New_York")));
        System.out.println("   Yerevan:  " + ZonedDateTime.now(ZoneId.of("Asia/Yerevan")));

        // 7. Convert meeting time from Yerevan to London and Los Angeles
        LocalDateTime meetingLocal = LocalDateTime.parse("2025-07-26T14:00");
        ZonedDateTime yerevanMeeting = meetingLocal.atZone(ZoneId.of("Asia/Yerevan"));
        ZonedDateTime londonMeeting = yerevanMeeting.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime laMeeting = yerevanMeeting.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));
        System.out.println("7. Meeting conversion:");
        System.out.println("   Yerevan:     " + yerevanMeeting);
        System.out.println("   London:      " + londonMeeting);
        System.out.println("   Los Angeles: " + laMeeting);

        // 8. Time difference between two LocalTime values
        LocalTime start = LocalTime.of(8, 0);
        LocalTime end = LocalTime.of(15, 45);
        Duration diff = Duration.between(start, end);
        System.out.println("8. Difference: " + diff.toHours() + " hours " + diff.toMinutesPart() + " minutes");

        // 9. Check if a date is Saturday or Sunday
        System.out.print("9. Enter a date to check weekend (yyyy-MM-dd): ");
        LocalDate checkDate = LocalDate.parse(scanner.nextLine().trim());
        DayOfWeek day = checkDate.getDayOfWeek();
        boolean isWeekend = (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY);
        System.out.println("   " + day + " -> " + (isWeekend ? "Weekend" : "Weekday"));

        // 10. Print all available time zone IDs
        System.out.println("10. Available ZoneIds:");
        ZoneId.getAvailableZoneIds().stream()
                .sorted()
                .forEach(System.out::println);

        scanner.close();
    }
}
