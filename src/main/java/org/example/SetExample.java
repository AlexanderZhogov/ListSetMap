package org.example;
import java.util.*;

public class SetExample {
    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();

        // Добавим одинаковые элементы в разные типы Set
        for (String color : List.of("Red", "Blue", "Green", "Orange", "Black", "Yellow", "Purple", "Blue")) {
            hashSet.add(color);
            linkedHashSet.add(color);
            treeSet.add(color);
        }

        System.out.println("HashSet:       " + hashSet);   // порядок непредсказуем
        System.out.println("LinkedHashSet: " + linkedHashSet);  // порядок добавляния
        System.out.println("TreeSet:       " + treeSet);    // порядок по алфавиту
    }
}
