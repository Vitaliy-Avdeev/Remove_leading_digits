import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("John", "Mary", "Peter", "Алиса");
        List<String> modifiedNames = names.stream()
                .map(name -> name.substring(1)) // удаление первой буквы из каждого имени
                .sorted() // сортировка списка
                .collect(Collectors.toList());
        System.out.println(modifiedNames); // [ohn, ary, eter, ohn, лиса]
    }
}