import com.algo.sorting.quick.QuickSort;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        QuickSort sorter = new QuickSort();

        // Tableau de test
        int[] data = {12, 7, 14, 9, 10, 11, 6};

        System.out.println("Tableau initial : " + Arrays.toString(data));
        System.out.println("-------------------------------------------");

        sorter.sort(data);

        System.out.println("-------------------------------------------");
        System.out.println("Tableau trié : " + Arrays.toString(data));
    }
}
