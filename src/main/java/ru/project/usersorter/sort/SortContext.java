package ru.project.usersorter.sort;

import ru.project.usersorter.collection.CustomList;

import java.util.Comparator;

/**
 * Контекст, который передаёт сортировку выбранной стратегии.
 *
 * @param <T> тип элементов коллекции
 */
public class SortContext<T> {

    private SortStrategy<T> strategy;

    public SortContext(SortStrategy<T> strategy) {
        setStrategy(strategy);
    }

    /**
     * Позволяет менять алгоритм сортировки во время работы программы.
     *
     * @param strategy новая стратегия
     * @throws IllegalArgumentException если стратегия равна null
     */
    public void setStrategy(SortStrategy<T> strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегия не может быть null");
        }
        this.strategy = strategy;
    }

    public void execute(CustomList<T> data, Comparator<? super T> comparator) {
        strategy.sort(data, comparator);
    }
}
