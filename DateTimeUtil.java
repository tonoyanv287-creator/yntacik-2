import java.time.*;
import java.util.Scanner;

public class DateTimeUtil {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1
        LocalDate now = LocalDate.now();
        System.out.println(now);

        // 2
        LocalDate d1 = LocalDate.parse("2025-12-31");
        System.out.println(d1);

        // 3
        LocalDate bday = LocalDate.parse("2000-06-15");
        Period p = Period.between(bday, now);
        System.out.println(p.getYears());

        // 4
        String s1 = sc.nextLine();
        LocalDate d2 = LocalDate.parse(s1);
        System.out.println(d2.plusDays(100));

        // 5
        LocalTime t = LocalTime.now();
        System.out.println(t);

        // 6
        System.out.println(ZonedDateTime.now(ZoneId.of("Asia/Tokyo")));
        System.out.println(ZonedDateTime.now(ZoneId.of("America/New_York")));
        System.out.println(ZonedDateTime.now(ZoneId.of("Asia/Yerevan")));

        // 7
        LocalDateTime m = LocalDateTime.of(2025, 7, 26, 14, 0);
        ZonedDateTime ev = m.atZone(ZoneId.of("Asia/Yerevan"));
        ZonedDateTime lon = ev.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime la = ev.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));
        System.out.println(lon);
        System.out.println(la);

        // 8
        LocalTime start = LocalTime.parse("08:00");
        LocalTime end = LocalTime.parse("15:45");
        Duration diff = Duration.between(start, end);
        System.out.println(diff.toHours() + " " + diff.toMinutesPart());

        // 9
        String s2 = sc.nextLine();
        LocalDate d3 = LocalDate.parse(s2);
        DayOfWeek w = d3.getDayOfWeek();
        if (w == DayOfWeek.SATURDAY || w == DayOfWeek.SUNDAY) {
            System.out.println(w);
        }

        // 10
        for (String z : ZoneId.getAvailableZoneIds()) {
            System.out.println(z);
        }
    }
}
