package ru.naumen.collection.task4;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Supplier;

public class ConcurrentCalculationManager<T> {

    //Потокобезопасная очередь
    // Гарантирует порядок FIFO
    // операция add() O(1) - добавление в очередь
    // операция take() O(1) - извлечение из очереди, заблокирует поток пока не появится элемент (чтобы null не получить)
    // мы используем очередь, чтоб в итоге вывести задачи в нужном порядке

    //CompletableFuture - класс, который продставляет возможность для ассихронной работы
    // supplyAsync() - используется для асихронного выполнения задач O(1)
    // future - кладется в очередь в порядке вызова addTask(), поэтому в очереди нужный порядок(это не результат)
    // join() - блокирует текущий поток , пока задача не будет готова. O(1)

    // Общая алгоритмическая сложность: O(n) для всех задач
    private final BlockingQueue<CompletableFuture<T>> results = new LinkedBlockingQueue<>();

    /**
     * Добавить задачу на параллельное вычисление
     */
    public void addTask(Supplier<T> task) {
        CompletableFuture<T> future = CompletableFuture.supplyAsync(task);
        results.add(future);
    }

    /**
     * Получить результат вычисления.
     * Возвращает результаты в том порядке, в котором добавлялись задачи.
     */

    public T getResult() throws InterruptedException {
        CompletableFuture<T> future = results.take();
        return future.join();
    }
}
