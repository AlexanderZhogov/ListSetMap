package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {
    public static void main(String[] args) {
//        Deque<E> (читается как дэк) — это интерфейс двусторонней очереди из пакета java.util.
//        Он расширяет интерфейс Queue<E>, добавляя возможность добавлять и удалять элементы с обеих сторон — и спереди, и сзади.
//
//         Название расшифровывается так: Double Ended Queue → Deque
//
//         🧠 Ключевая идея
//
//        Если Queue — это только FIFO (First In, First Out), то Deque может работать и как FIFO, и как LIFO (Last In, First Out — как стек).
//
//        То есть Deque = очередь + стек.

        Deque<String> deque = new ArrayDeque<>(); // = new LinkedList<>();
        deque.addFirst("A"); // Добавляет в начало очереди. Кидает исключение если очередь полна
        deque.addFirst("A1");
        deque.offerFirst("B"); // То же самое, но возвращает false
        deque.addLast("C"); // Добавляет в конец очереди. Кидает исключение
        deque.offerLast("D"); // Добавляет в конец очереди. Возвращает false если не получилось
        deque.removeFirst(); //Удаляет и возвращает элемент из начала очереди. Бросает исключение если очередь пуста
        deque.pollFirst(); //Удаляет и возвращает элемент из начала очереди. Возвращает null если очередь пуста
        deque.removeLast(); //Удаляет и возвращает элемент из конца очереди. Бросает исключение если очередь пуста
        deque.pollLast(); //Удаляет и возвращает элемент из конца очереди. Возвращает null если очередь пуста
        deque.getFirst(); //Получить первый элемент не удаляя. Бросает исключение если пусто
        deque.peekFirst(); // Получить первый элемент не удаляя. Возвращает null если пусто
        deque.isEmpty();
        deque.size();
        deque.clear();

        deque.addLast("A1");
        deque.addLast("A2");
        deque.addLast("A3");
        deque.addLast("A4");
        deque.addLast("A5");
        deque.addLast("A6");
        System.out.println("Deque: "  + deque);

//        deque.addFirst("B1");
//        deque.addFirst("B2");
//        deque.addFirst("B3");
//        deque.addFirst("B4");
//        deque.addFirst("B5");
//        System.out.println("Deque после addFirst" + deque);

        System.out.println("RemoveFirst: " + deque.removeFirst() + " - работает как очередь");
        System.out.println("Deque после removeFirst: " + deque);
        System.out.println("RemoveLast: " + deque.removeLast() + " - работает как стэк");
        System.out.println("Deque после removeLast: " + deque);

    }
}
