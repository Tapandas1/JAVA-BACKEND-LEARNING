import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.Duration;

public class DateTimeExample {

    public static void main(String[] args) {

        // =====================================================
        // 1. LOCALDATE
        // =====================================================

        LocalDate today =
                LocalDate.now();

        System.out.println(
                "Today: " + today
        );


        // Create specific date

        LocalDate joiningDate =
                LocalDate.of(
                        2025,
                        6,
                        15
                );


        System.out.println(
                "Joining Date: "
                        + joiningDate
        );


        // =====================================================
        // 2. LOCALTIME
        // =====================================================

        LocalTime currentTime =
                LocalTime.now();

        System.out.println(
                "Time: " + currentTime
        );


        // =====================================================
        // 3. LOCALDATETIME
        // =====================================================

        LocalDateTime now =
                LocalDateTime.now();

        System.out.println(
                "Date + Time: " + now
        );


        // =====================================================
        // 4. ADD DAYS
        // =====================================================

        LocalDate nextWeek =
                today.plusDays(7);

        System.out.println(
                "Next week: " + nextWeek
        );


        // =====================================================
        // 5. SUBTRACT DAYS
        // =====================================================

        LocalDate previousWeek =
                today.minusDays(7);

        System.out.println(
                "Previous week: "
                        + previousWeek
        );


        // =====================================================
        // 6. COMPARE DATES
        // =====================================================

        System.out.println(
                joiningDate.isBefore(today)
        );

        System.out.println(
                joiningDate.isAfter(today)
        );


        // =====================================================
        // 7. PERIOD
        // =====================================================

        Period period =
                Period.between(
                        joiningDate,
                        today
                );


        System.out.println(
                "Years: "
                        + period.getYears()
        );

        System.out.println(
                "Months: "
                        + period.getMonths()
        );

        System.out.println(
                "Days: "
                        + period.getDays()
        );


        // =====================================================
        // 8. DURATION
        // =====================================================

        LocalTime start =
                LocalTime.of(10, 0);

        LocalTime end =
                LocalTime.of(12, 30);


        Duration duration =
                Duration.between(
                        start,
                        end
                );


        System.out.println(
                "Hours: "
                        + duration.toHours()
        );

        System.out.println(
                "Minutes: "
                        + duration.toMinutes()
        );
    }
}