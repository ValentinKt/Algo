import com.algo.sorting.quick.QuickSort;
import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * Classe principale pour tester les algorithmes.
 * Note: En Java 21+, on pourrait utiliser une classe implicite,
 * mais nous gardons une structure explicite pour la clarté pédagogique.
 */
public class Main {
    public static void main(String[] args) {
        var sorter = new QuickSort();
        var data = new int[]{12, 7, 14, 9, 10, 11, 6};
        
        System.out.println(colorize("=== Démonstration des Algorithmes (Java 25 Best Practices) ===", ANSI_PURPLE));
        System.out.println("Tableau initial : " + Arrays.toString(data));
        
        sorter.sort(data, 0, data.length - 1);
        
        System.out.println(colorize("Tableau final trié : " + Arrays.toString(data), ANSI_GREEN));
    }
}
