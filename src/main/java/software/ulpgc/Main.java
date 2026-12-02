package software.ulpgc;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Juan", LocalDate.of(1980, 3, 20));

        System.out.println("La edad de " + person.getName() + " es " + person.age());
    }
}