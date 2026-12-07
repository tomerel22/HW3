package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counters = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character ch : dict.keySet()) {
				if (!counters.containsKey(ch)) {
					counters.put(ch, new HashMap<>());
				}
				Map<String, Integer> stringCounts = counters.get(ch);
				for (String s : dict.get(ch)) {
					if (stringCounts.containsKey(s)) {
						stringCounts.put(s, stringCounts.get(s) + 1);
					} else {
						stringCounts.put(s, 1);
					}
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character ch : counters.keySet()) {
			Map<String, Integer> stringCounts = counters.get(ch);
			int max = 0;
			for (String s : stringCounts.keySet()) {
				if (stringCounts.get(s) > max) {
					max = stringCounts.get(s);
				}
			}
			result.put(ch, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, new Comparator<Integer>() {
			@Override
			public int compare(Integer x, Integer y) {
				return Double.compare(Math.cos(x % p), Math.cos(y % p));
			}
		});
		return sorted;
	}
}
