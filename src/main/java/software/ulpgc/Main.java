package software.ulpgc;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Adrián", LocalDate.of(2006, 7, 26));

        System.out.println(person.name() + " age is " + person.age());
    }
}