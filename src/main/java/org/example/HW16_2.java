package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class HW16_2 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 100; i <= 1000 ; i++) {
            numbers.add(i);
        }
        System.out.println(numbers);

//Альтернатива
        List<Integer> numbers1 = IntStream.rangeClosed(100, 1000)
                .boxed()
                .toList();
        System.out.println(numbers);

//Задача 3
        List<Integer> odds = new ArrayList<>();
        for (Integer x : numbers){
            if(x % 2 == 1){
                odds.add(x);
            }
        }
        System.out.println(odds);

//        numbers.removeIf(x -> x % 2 == 0);
//        System.out.println(numbers);


    }
}
