package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
//Начнём с List — самого базового типа.
//Он похож на массив, но умеет динамически менять размер

//        List<String> fruits = new ArrayList<>();
//        fruits.add("Apple");
//        fruits.add("Banana");
//        fruits.add("Orange");
//        fruits.add("Banana");
//
//        List<String> altFruits = new ArrayList<>(List.of("Apple", "Banana", "Orange"));
//
//        System.out.println(fruits); // [Apple, Banana, Orange]
//
//        fruits.add("Kiwi");        // добавить элемент
//        System.out.println(fruits);
//        fruits.get(1);             // получить элемент по индексу
//        System.out.println(fruits.get(2));
//        fruits.set(0, "Mango");    // заменить элемент
//        System.out.println(fruits);
//        fruits.remove("Banana");   // удалить по значению
//        System.out.println("Remove: " + fruits);
//        fruits.remove(2);          // удалить по индексу
//        fruits.size();             // узнать размер
//        System.out.println("Size: " + fruits.size());
//        fruits.contains("Apple");  // проверить наличие
//        System.out.println("Contains: " + fruits.contains("Apple"));
//        fruits.clear();            // удалить все
//        System.out.println("Clear: " + fruits);

// Второй тип коллекций — Set.
// Он как математическое множество:
//❌ не хранит дубликаты,
//❌ не гарантирует порядок (в зависимости от реализации).
//Set автоматически удаляет дубликаты — в нём каждая вещь хранится только один раз.

        Set<String> colors = new HashSet<>();
        colors.add("R1");
        colors.add("R2");
        colors.add("R3");
        colors.add("R4");
        colors.add("R5");
        colors.add("R6");
        colors.add("R7");

        System.out.println("colors: " + colors); // ?

        colors.add("Green");      // добавить элемент
        colors.remove("Red");     // удалить
        System.out.println("Remove null: " + colors.remove("Red"));
        colors.contains("Blue");  // проверить наличие
        colors.size();            // узнать количество элементов
        colors.clear();           // очистить множество
//🧩 Важно: порядок элементов в HashSet не гарантирован.
//Если хочешь сохранять порядок добавления, используй LinkedHashSet.
//Если нужен автоматический алфавитный порядок, используй TreeSet.


//Map (ключ → значение)
//Аналогия:📖 как словарь, где слово — ключ, а его определение — значение.


        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 22);
        ages.put("Bob", 50);

        System.out.println(ages); // {Alice=25, Bob=30, Charlie=22}

        ages.put("Bob", 30);         // добавить или заменить значение
        ages.get("Alice");           // получить значение по ключу
        System.out.println("Get: " + ages.get("Alice"));
        ages.remove("Charlie");      // удалить пару по ключу
        ages.containsKey("Bob");     // проверить наличие ключа
        ages.containsValue(25);      // проверить наличие значения
        ages.keySet();               // получить все ключи
        ages.values();               // получить все значения
        ages.entrySet();             // получить все пары ключ–значение
        System.out.println(ages);
        System.out.println(ages.entrySet());




    }
}