import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookShelfOrginizer {
    private static final int shelves_count = 5;

    public static List<List<String>> distributedBooks(List<String> booksTitles) {
        // 1. Сортируем книги по алфавиту
        Collections.sort(booksTitles);
        // 2. Создаем 5 полок
        List<List<String>> shelves = new ArrayList<>(shelves_count);
        for (int i = 0; i < shelves_count; i++) {
            shelves.add(new ArrayList<>());
        }
        // 3. Распределяем книги по полкам
        for (int i = 0; i < booksTitles.size(); i++) {
            int shelfindex = i % shelves_count;
            shelves.get(shelfindex).add(booksTitles.get(i));
        }
        return shelves;
    }
}
