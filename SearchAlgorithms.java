package model;

import java.util.ArrayList;
import java.util.List;

/** Recursive searching. Binary Search is used (see the report for the justification). */
public final class SearchAlgorithms {

    private SearchAlgorithms() {
    }

    /**
     * Finds every employee with the given name in a list that is already sorted by name.
     * Returns an empty list if there is no match.
     */
    public static List<Employee> findByName(List<Employee> sorted, String name) {
        List<Employee> matches = new ArrayList<>();
        int first = binarySearchFirst(sorted, name.trim(), 0, sorted.size() - 1);
        if (first == -1) {
            return matches;
        }
        // Names can repeat, so collect all neighbours that have the same name
        int i = first;
        while (i < sorted.size() && sorted.get(i).getName().equalsIgnoreCase(name.trim())) {
            matches.add(sorted.get(i));
            i++;
        }
        return matches;
    }

    /** Recursive binary search that returns the index of the FIRST match, or -1. */
    private static int binarySearchFirst(List<Employee> sorted, String target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        int cmp = String.CASE_INSENSITIVE_ORDER.compare(sorted.get(mid).getName(), target);
        if (cmp == 0) {
            int earlier = binarySearchFirst(sorted, target, low, mid - 1);
            return earlier != -1 ? earlier : mid;
        }
        if (cmp > 0) {
            return binarySearchFirst(sorted, target, low, mid - 1);
        }
        return binarySearchFirst(sorted, target, mid + 1, high);
    }
}
