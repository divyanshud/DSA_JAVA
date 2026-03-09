package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

//https://www.geeksforgeeks.org/problems/alien-dictionary/1
public class AlienDictionary {

    private ArrayList<ArrayList<Integer>> createGraph(String[] words) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        // Initialize all 26 nodes upfront, but we will only consider those that appear in the input
        for (int i = 0; i < 26; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < words.length - 1; i++) {
            String word1 = words[i];
            String word2 = words[i + 1];
            int minLength = Math.min(word1.length(), word2.length());
            // Invalid case: word1 is longer and word2 is a prefix of word1
            // e.g. "abc" before "ab" is impossible in any valid ordering
            if (word1.length() > word2.length() && word1.startsWith(word2)) {
                return null; // signal invalid input
            }
            for (int j = 0; j < minLength; j++) {
                if (word1.charAt(j) != word2.charAt(j)) {
                    graph.get(word1.charAt(j) - 'a').add(word2.charAt(j) - 'a');
                    break;
                }
            }
        }
        return graph;
    }

    public String findOrder(String[] words) {
        ArrayList<ArrayList<Integer>> graph = this.createGraph(words);
        // null means invalid input detected in createGraph
        if (graph == null) {
            return "";
        }

        // Track only characters present in input
        boolean[] seen = new boolean[26];
        for (String word : words) {
            for (char c : word.toCharArray()) {
                seen[c - 'a'] = true;
            }
        }

        int[] inDegree = new int[26];
        for (int i = 0; i < 26; i++) {
            for (int outV : graph.get(i)) {
                inDegree[outV]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        // Only enqueue seen characters
        for (int i = 0; i < 26; i++) {
            if (seen[i] && inDegree[i] == 0) {
                q.add(i);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        while (!q.isEmpty()) {
            int vertex = q.poll();
            result.add(vertex);
            for (int outV : graph.get(vertex)) {
                inDegree[outV]--;
                if (inDegree[outV] == 0) {
                    q.add(outV);
                }
            }
        }

        // Count total seen characters
        int totalSeen = 0;
        for (boolean b : seen) if (b) totalSeen++;

        // Cycle detected
        if (result.size() != totalSeen) {
            return "";
        }

        return result.stream().map(c -> String.valueOf((char) (c + 'a')))
                .reduce("", (a, b) -> a + b);
    }

    public static void main(String[] args) {
        String[] words = {"baa", "abcd", "abca", "cab", "cad"};
        String[] words2 = {"abc", "ab"};
        AlienDictionary alienDictionary = new AlienDictionary();
        String result = alienDictionary.findOrder(words);
        System.out.println(result);
        String result2 = alienDictionary.findOrder(words2);
        System.out.println(result2);
    }
}
