package gtrd.nb.rublov.io;

import java.time.DateTimeException;
import java.time.Month;

public final class MonthDays {
    private MonthDays() {
    }

    public static int count(int month) {
        try {
            return Month.of(month).length(false);
        } catch (DateTimeException exception) {
            throw new IllegalArgumentException("Номер місяця має бути від 1 до 12.", exception);
        }
    }
}
