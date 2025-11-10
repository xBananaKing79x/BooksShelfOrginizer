import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookShelfOrginizer {
    private static final int shelves_count = 5;

    public static List<List<String>> distributedBooks(List<String> booksTitles) {
        Collections.sort(booksTitles);
        List<List<String>> shelves = new ArrayList<>(shelves_count);
        for (int i = 0; i < shelves_count; i++) {
            shelves.add(new ArrayList<>());
        }
        for (int i = 0; i < booksTitles.size(); i++) {
            int shelfindex = i % shelves_count;
            shelves.get(shelfindex).add(booksTitles.get(i));
        }
        return shelves;
    }
}
