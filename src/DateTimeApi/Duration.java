package DateTimeApi;

import java.time.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Duration {

    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2025, 5, 12);
        LocalDate sendDate = LocalDate.of(2025, 11, 28);

        LocalTime startTime = LocalTime.of(8, 12, 15);
        LocalTime endTime = LocalTime.of(16, 8, 30);

        LocalDateTime startDateTime = LocalDateTime.of(2026, 12, 25, 12, 32, 30);
        LocalDateTime endDteTime = LocalDateTime.of(2026, 6, 12, 10, 23, 12);

       // Duration duration = Duration.between();
        // System.out.println(duration.toM);
    }


}
