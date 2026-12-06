package leetcode.hard;

import java.util.*;

public class LC2097_ValidArrangementOfPairs {
    public static void main(String[] args) {
        LC2097_ValidArrangementOfPairs lc = new LC2097_ValidArrangementOfPairs();

        int[][] pairs = new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}};

        int[][] res = lc.validArrangement(pairs);

        for(int[] num : res){
            System.out.println(Arrays.toString(num));
        }
    }

//  Time Complexity - O(n)
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            out.put(start, out.getOrDefault(start, 0) + 1);
            in.put(end, in.getOrDefault(end, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : graph.keySet()) {
            if (out.getOrDefault(node, 0) > in.getOrDefault(node, 0)) {
                start = node;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).remove(graph.get(node).size() - 1));
            } else {
                path.add(new int[]{node});
                stack.pop();
            }
        }

        Collections.reverse(path);

        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            answer[i][0] = path.get(i)[0];
            answer[i][1] = path.get(i + 1)[0];
        }

        return answer;
    }
}
