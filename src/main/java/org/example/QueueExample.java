package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
//        Queue<E> — это интерфейс из пакета java.util, который расширяет Collection<E> и описывает
//        очередь (queue) — структуру данных, работающую по принципу FIFO (First In, First Out — «первым пришёл, первым ушёл»).
//
//        То есть элементы добавляются в конец и извлекаются из начала очереди.

//        Queue как интерфейс — это контракт. Он определяет, какие операции доступны, но не реализует их.
//        Реализация выбирается через конкретный класс. Вариантов реализации десятки.
//        В нашем учебном случае предлагается LinkedList

        Queue<String> queue = new LinkedList<>();
        queue.add("A"); //Добавляет элемент в конец очереди. Бросает IllegalStateException если очередь полна.
        queue.add("A1");
        queue.offer("B"); //Добавляет элемент в конец очереди. Возвращает false если очередь полна
        queue.remove(); //Удаляет и возвращает элемент из начала очереди. Бросает исключение если очередь пуста
        queue.poll(); //Удаляет и возвращает элемент из начала очереди. Возвращает null если очередь пуста
        queue.element(); //Возвращает, не удаляя элемент из начала очереди. Бросает исключение, если пусто
        queue.peek(); //Возвращает, не удаляя элемент из начала очереди. Возвращает null, если пусто
        queue.size(); //размер
        queue.isEmpty(); //проверяет на пустоту
        queue.clear(); //удаляет все элементы из очереди

        System.out.println(queue);
        queue.add("A1");
        queue.add("A2");
        queue.add("A3");
        queue.add("A4");
        queue.add("A5");
        queue.add("A6");
        queue.add("A7");
        System.out.println(queue);
        System.out.println("Remove(): " + queue.remove());
        System.out.println("После Remove: " + queue);

    }
}
