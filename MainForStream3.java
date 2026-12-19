package functional_Inteface_andLambda;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainForStream3 {
    static void main(String[] args) {
        List<String> names2 = Arrays.asList("John", "Jason", "Lucia", "Bob", "Charlie", "Clara");
//1
        Map<String, List<String>> groupedByLetterOfName = names2.stream()
                .collect(Collectors.groupingBy(n ->n.substring(0,1)));
        System.out.println("Задача 1: " + groupedByLetterOfName);

        List<Integer> numbers2 = Arrays.asList(436, 3278, 3284, 9888, 12, 67, 899);
//2
        Map<Boolean, List<Integer>> numbersByParity = numbers2.stream()
                .collect(Collectors.groupingBy(numb -> numb % 2 == 0));
        System.out.println("Задача 2: " + numbersByParity);
//3
        double averageNumber = numbers2.stream()
                .collect(Collectors.averagingInt(n -> n));
        System.out.println("Задача 3: " + averageNumber);
    }
}
