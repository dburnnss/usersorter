package ru.project.usersorter.sort;

import ru.project.usersorter.collection.CustomList;

import java.util.Comparator;


public class SortContext<T> {

    private SortStrategy<T> strategy;

    public SortContext(SortStrategy<T> strategy) {
        setStrategy(strategy);
    }

  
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
