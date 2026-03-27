package com.example.soccerapp.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Repository<T> {

    // 🔹 Store items
    protected List<T> items;

    // 🔹 Constructor
    public Repository() {
        items = new ArrayList<>();
    }

    // 🔹 Get all items
    public List<T> getAll() {
        return items;
    }

    // 🔹 Add item
    public void add(T item) {
        items.add(item);
    }

    // 🔹 FILTER USING LAMBDA (IMPORTANT PART)
    public List<T> filter(Predicate<T> predicate) {

        List<T> filteredList = new ArrayList<>();

        for (T item : items) {
            if (predicate.test(item)) {   // 🔥 Lambda applied here
                filteredList.add(item);
            }
        }

        return filteredList;
    }
}