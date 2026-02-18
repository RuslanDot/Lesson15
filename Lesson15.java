package homework;

import java.util.Scanner;

public class Lesson15 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Advisor advisor = new AdvisorImpl();

        while (true) {
            System.out.print("Введіть день тижня (MONDAY, TUESDAY, ...): ");
            String input = scanner.nextLine().toUpperCase();

            try {
                Day day = Day.valueOf(input);
                advisor.advise(day);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Невірний день тижня. Спробуйте ще раз.\n");
            }
        }
    }
}

enum Day {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}

interface Advisor {
    void advise(Day day);
}

class AdvisorImpl implements Advisor {

    @Override
    public void advise(Day day) {
        switch (day) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println(
                        "Випий кави,зроби перерву,посміхнись."
                );
                break;

            case FRIDAY:
                System.out.println("Happy Friday!");
                break;

            case SATURDAY:
            case SUNDAY:
                System.out.println(
                        "Відвідай кавʼярню с гарним крайовидом."
                );
                break;
        }
    }
}