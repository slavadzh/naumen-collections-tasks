package ru.naumen.collection.task3;

import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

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
    // HashMap:
    // Отлично подходит для анализа частоты элемента
    // Операции put() и get() имеют сложность O(1)
    // В худшем случае при коллизиях сложность может деградировать до O(n)
    // Для строк коллизии редки из-за хеш-функции стринга

    //Stream API:
    //sorted - O(m log m) - где m кол-во уникальных слов в hashmap
    // limit(10) - O(1)
    // collect - O(k) в нашем случае k=10

    // Общая сложность алгоритма: O(n + m log m)
    // где n - общее количество слов, m - количество уникальных слов

    private static final Map<String, Integer> map = new HashMap<>();

    private static final Path WAR_AND_PEACE_FILE_PATH = Path.of("src/main/resources",
            "Лев_Толстой_Война_и_мир_Том_1,_2,_3,_4_(UTF-8).txt");

    public static void main(String[] args) {
        new WordParser(WAR_AND_PEACE_FILE_PATH)
                .forEachWord(word -> {
                    if (map.containsKey(word)) {
                        map.put(word, map.get(word) + 1);
                    }
                    else {
                        map.put(word, 1);
                    }
                });
        printWords("TOP");
        printWords("LAST");
    }

    private static void printWords(String type) {
        System.out.println(type + " 10 наиболее используемых слов:");
        List<Map.Entry<String, Integer>> wordList = map.entrySet()
                .stream()
                .sorted(type.equals("TOP")
                        ? Map.Entry.<String, Integer>comparingByValue().reversed()
                        : Map.Entry.comparingByValue())
                .limit(10)
                .collect(Collectors.toList());


        for (int i = 0; i < wordList.size(); i++) {
            System.out.println(wordList.get(i).getKey() + " - " + wordList.get(i).getValue() + " раз(а)");
        }
    }
}
