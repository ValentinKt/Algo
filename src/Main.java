import com.algo.sorting.quick.QuickSort;
import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/// Classe principale pour tester les algorithmes.
/// En Java 25, nous utilisons des méthodes main d'instance.
public class Main {
    void main() {
        var sorter = new QuickSort();
        var data = new int[]{12, 7, 14, 9, 10, 11, 6};
        
        IO.println(colorize("=== Démonstration des Algorithmes (Java 25 Best Practices) ===", ANSI_PURPLE));
        IO.println("Tableau initial : " + Arrays.toString(data));
        
        sorter.sort(data, 0, data.length - 1);
        
        IO.println(colorize("Tableau final trié : " + Arrays.toString(data), ANSI_GREEN));
    }
}
