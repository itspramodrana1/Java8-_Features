package DateTimeApi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {

        LocalDate ld = LocalDate.now();
        LocalTime lt = LocalTime.now();
        LocalDateTime ldt = LocalDateTime.now();

        System.out.println(ld);
        System.out.println(lt);
        System.out.println(ldt);

        ld = LocalDate.of(2025,3,12);
        lt = LocalTime.of(18, 3, 12);
        ldt = LocalDateTime.of(2023, 4, 13, 12, 30, 12);

        ld = ld.plusDays(2);
        lt = lt.plusMinutes(3);
        ldt = ldt.minusYears(3);

        System.out.println();

        System.out.println(ld);
        System.out.println(lt);
        System.out.println(ldt);

    }
}
