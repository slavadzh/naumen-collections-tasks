package ru.naumen.collection.task3;

import java.nio.file.Path;
import java.util.*;

/**
 * <p>Написать консольное приложение, которое принимает на вход произвольный текстовый файл в формате txt.
 * Нужно собрать все встречающийся слова и посчитать для каждого из них количество раз, сколько слово встретилось.
 * Морфологию не учитываем.</p>
 * <p>Вывести на экран наиболее используемые (TOP) 10 слов и наименее используемые (LAST) 10 слов</p>
 * <p>Проверить работу на романе Льва Толстого “Война и мир”</p>
 *
 * @author vpyzhyanov
 * @since 19.10.2023
 */
public class WarAndPeace
{

    private static final Map<String, Integer> map = new LinkedHashMap<>();

    private static final Path WAR_AND_PEACE_FILE_PATH = Path.of("src/main/resources",
            "Лев_Толстой_Война_и_мир_Том_1,_2,_3,_4_(UTF-8).txt");

    /*
        Используем LinkedHashMap , потому что по нему быстрее итерироваться, чем по обычному HashMap
        merge O(1), поэтому для всей последовательность O(n)
        Используем две очереди с приоритетом для top и last слов
        Пробегаемся по ключам мапы O(n)
        Cортировка очередей O(mlogm) где m=10 потому что это размер очереди это примерно равно O(1)

        Создаем LinkedList, чтобы правильно вывести последовательность из очереди O(10)
        И выводим результат O(10)

        Общая сложность: O(n)
    */
    public static void main(String[] args) {
        new WordParser(WAR_AND_PEACE_FILE_PATH)
                .forEachWord(word -> {
                    map.merge(word, 1, Integer::sum);
                });

        PriorityQueue<Map.Entry<String, Integer>> top10 = new PriorityQueue<>(11, Comparator.comparing(Map.Entry::getValue));

        PriorityQueue<Map.Entry<String, Integer>> last10 = new PriorityQueue<>(11,
                Comparator.comparingInt(Map.Entry<String, Integer>::getValue).reversed());

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            top10.offer(entry);
            if(top10.size() > 10) {
                top10.poll();
            }

            last10.offer(entry);
            if(last10.size() > 10) {
                last10.poll();
            }
        }

        List<Map.Entry<String, Integer>> top10Result = new LinkedList<>();
        while(!top10.isEmpty()) {
            top10Result.addFirst(top10.poll());
        }
        List<Map.Entry<String, Integer>> last10Result = new LinkedList<>();
        while(!last10.isEmpty()) {
            last10Result.addFirst(last10.poll());
        }

        System.out.println("TOP 10 наиболее используемых слов:");

        top10Result.forEach(top ->
                System.out.println(top.getKey() + " - " + top.getValue() + " раз(а)"));

        System.out.println("LAST 10 наименее используемых:");

        last10Result.forEach(last ->
                System.out.println(last.getKey() + " - " + last.getValue() +  " раз(а)"));

    }
}
