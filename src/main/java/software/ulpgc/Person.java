package software.ulpgc;

import java.time.LocalDate;

public class Person {

    private static final int DAYS_PER_YEAR = 365;

    private String name;
    private LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String name() {
        return name;
    }

    public LocalDate birthDate() {
        return birthDate;
    }

    public int age() {
        return toYears(LocalDate.now().toEpochDay() - birthDate.toEpochDay());
    }

    public int toYears(long days) {
        return (int) (days / DAYS_PER_YEAR);
    }
}
