package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Recursive sorting. Merge Sort is used (see the report for the justification). */
public final class SortingAlgorithms {

    private SortingAlgorithms() {
    }

    /** Returns a new sorted list. The original list is not changed. */
    public static <T> List<T> mergeSort(List<T> items, Comparator<? super T> cmp) {
        if (items.size() <= 1) {
            return new ArrayList<>(items);
        }
        int mid = items.size() / 2;
        List<T> left = mergeSort(items.subList(0, mid), cmp);
        List<T> right = mergeSort(items.subList(mid, items.size()), cmp);
        return merge(left, right, cmp);
    }

    private static <T> List<T> merge(List<T> left, List<T> right, Comparator<? super T> cmp) {
        List<T> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            // <= keeps equal items in their original order (stable)
            if (cmp.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }
}
