import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> books = Arrays.asList(
                "Война и мир",
                "1984",
                "Мастер и Маргарита",
                "Преступление и наказание",
                "Анна Каренина",
                "Убить пересмешника",
                "Гарри Поттер и философский камень",
                "Над пропастью во ржи",
                "Властелин колец",
                "Дон Кихот",
                "Алиса в Стране чудес"
        );
        List<List<String>> result = BookShelfOrginizer.distributedBooks(books);
        for (int i = 0; i < result.size(); i++) {
            System.out.println("Полка " + (i+1) + ": " + result.get(i));
        }

        BookShelfOrginizer.getBook(books, 15);
    }
}