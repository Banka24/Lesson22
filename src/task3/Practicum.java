package task3;

import java.util.Optional;

public class Practicum {
    static void main() {
        SearchService searchService = new SearchService();

        Optional<Candy> result = searchService.search("Африка");
        if (result.isPresent()) {
            Candy candy = result.get();
            System.out.println("Товар " + candy.name + " доступен в количестве " + candy.amount + " кг по цене " + candy.price + " руб за кг");
        } else {
            System.out.println("Данный товар не найден.");
        }
    }
}