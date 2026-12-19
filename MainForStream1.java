package functional_Inteface_andLambda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainForStream1 {
    static void main(String[] args) {
//1
        List<String> fruits = Arrays.asList("apple","orange","kiwi","cherry","pineapple");

        List<String> newList = fruits.stream()
                .filter(s -> s.length()>5)
                .collect(Collectors.toList());
        System.out.println("Задача 1: " + newList);
//2
        List<Integer> numbers = Arrays.asList(18, 54, 35, 20, 17);

        List<Integer> listInt5 = numbers.stream()
                .filter(x -> x % 5 == 0)
                .collect(Collectors.toList());
        System.out.println("Задача 2: " + listInt5);
//3
         List<Integer> stringToInt = fruits.stream()
                 .map(st -> st.length())
                 .collect(Collectors.toList());
        System.out.println("Задача 3: " + stringToInt);
//4
        List<Integer> squareNumbers = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Задача 4: " + squareNumbers);
//5
         List<Integer> elements = Arrays.asList(1, 1, 6, 9, 6, 2003, 9, 2000);

         List<Integer> uniqueElements = elements.stream()
                 .distinct()
                 .collect(Collectors.toList());
        System.out.println("Задача 5: " + uniqueElements);
    }
}
