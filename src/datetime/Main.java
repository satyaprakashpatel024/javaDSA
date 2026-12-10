package datetime;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        String now1 = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss a").withLocale(Locale.ENGLISH)).toUpperCase();
        System.out.println("Current date : " + now + " Time : " + now1);
    }
}
