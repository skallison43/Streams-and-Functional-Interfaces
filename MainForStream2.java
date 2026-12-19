package functional_Inteface_andLambda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MainForStream2 {
    static void main(String[] args) {
        List <Integer> numbers = Arrays.asList(13276,478,1234,9000,12300);
//1
        int biggestNumber = numbers.stream()
                .max(Comparator.naturalOrder())
                .orElse(0);
        System.out.println("Задача 1: " + biggestNumber);
//2
        int smallestNumber = numbers.stream()
                .min(Comparator.naturalOrder())
                .orElse(0);
        System.out.println("Задача 2: " + smallestNumber);
//3
        int totalSum = numbers.stream()
                .mapToInt(n -> n)
                .sum();
        System.out.println("Задача 3: " + totalSum);
//4
        List<String> names = Arrays.asList("Агата", "Николай", "Борис", "Боб", "Евгений");
        Optional<String> nameWithB = names.stream()
                .filter(s -> s.startsWith("Б"))
                .findFirst();
        System.out.println("Задача 4: " + nameWithB);
//5
        boolean hasEvenNumber = numbers.stream()
                .anyMatch(n -> n % 2 == 0);
        System.out.println("Задача 5: есть ли в списке чисел четное число? Ответ: " + hasEvenNumber);
    }
}
