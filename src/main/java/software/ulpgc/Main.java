package software.ulpgc;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Romina", LocalDate.of(2006, 9, 28));

        System.out.println(person.name() + " tiene " + person.age() + " años");
    }
}