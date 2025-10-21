package org.example;

import java.util.ArrayList;
import java.util.List;

public class Extra {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (Integer i = 100; i <= 1000; i++) {
            numbers.add(i);
        }
        System.out.println(numbers);

        List<Integer> odds = new ArrayList<>();
        for (Integer i = 0; i < numbers.size(); i++){
            Integer x = numbers.get(i);
            if(x % 2 == 1){
                odds.add(x);
            }
        }
        System.out.println(odds);



    }
}
