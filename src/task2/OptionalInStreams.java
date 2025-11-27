package task2;

import java.util.stream.Stream;

public class OptionalInStreams {

    static void main() {
        Stream.of(1, 2, 3, 4, 5)
                .filter(number -> number % 2 == 0)
                .findFirst()
                .ifPresentOrElse(
                    number -> System.out.println("Найдено чётное число: " + number),
                    () -> System.out.println("Чётное число не найдено")
                );
    }
}