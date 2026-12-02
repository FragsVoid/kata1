package software.ulpgc;

import java.time.LocalDate;
import java.time.Period;

public record Person(String name, LocalDate birthday) {

    public int age() {
        return Period.between(birthday, LocalDate.now()).getYears();
    }
}
