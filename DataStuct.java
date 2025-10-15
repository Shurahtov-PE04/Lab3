import java.util.*;

public class DataProcessor {
    public static int findSmallestValue(Queue<Integer> collection) {
        if (collection.isEmpty()) {
            throw new RuntimeException("Collection contains no elements");
        }
        int currentMin = Integer.MAX_VALUE;
        for (int value : new PriorityQueue<>(collection)) {
            if (value < currentMin) {
                currentMin = value;
            }
        }
        return currentMin;
    }

    public static void main(String[] args) {
        Queue<Integer> numberStorage = new PriorityQueue<>((a, b) -> b - a);
        
        // Добавляем тестовые данные
        numberStorage.offer(8);
        numberStorage.offer(4);
        numberStorage.offer(15);
        numberStorage.offer(3);

        // Первая задача обработки
        System.out.println("Наибольшее значение в коллекции: " + numberStorage.peek());
        System.out.println("Количество элементов: " + numberStorage.size());

        // Вторая задача обработки
        System.out.println("Наименьшее значение в коллекции: " + findSmallestValue(numberStorage));

        // Альтернативный подход мог бы использовать другую структуру данных:
        /*
        NavigableSet<Integer> sortedSet = new TreeSet<>();
        Collections.addAll(sortedSet, 8, 4, 15, 3);
        
        System.out.println("Максимум: " + sortedSet.last());
        System.out.println("Размер: " + sortedSet.size());
        System.out.println("Минимум: " + sortedSet.first());
        */
    }
}
