package task1;

import java.util.Optional;

public class OptionalNameDemo {

    static Optional<String> requestUserName() {
        String username = "";
        return username.isBlank() ? Optional.of(username) : Optional.empty();
    }

    static void main() {
        Optional<String> maybeName = requestUserName();
        if (maybeName.isPresent()) {
            String name = maybeName.get();
            System.out.println("Привет, " + name + "!");
        } else {
            System.out.println("Ваше право не называть имя!");
        }
    }
}