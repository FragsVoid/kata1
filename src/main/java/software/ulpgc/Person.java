package software.ulpgc;

import java.time.LocalDate;
import java.time.Period;

public class Person {

    private static final int DAYS_PER_YEAR = 365;

    private String name;
    private LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int age() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
