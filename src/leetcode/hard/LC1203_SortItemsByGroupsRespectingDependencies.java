package leetcode.hard;

import java.util.*;

public class LC1203_SortItemsByGroupsRespectingDependencies {
    public static void main(String[] args) {
        LC1203_SortItemsByGroupsRespectingDependencies lc = new LC1203_SortItemsByGroupsRespectingDependencies();

        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        java.util.List<java.util.List<Integer>> beforeItems = new java.util.ArrayList<>(java.util.Arrays.asList(new java.util.ArrayList<Integer>(), new java.util.ArrayList<Integer>(java.util.Arrays.asList(6)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(5)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(6)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(3, 6)), new java.util.ArrayList<Integer>(), new java.util.ArrayList<Integer>(), new java.util.ArrayList<Integer>()));

        System.out.println(Arrays.toString(lc.sortItems(n, m, group, beforeItems)));
    }

//  Time Complexity - O(n + m + E)
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int g = m;
        int[] gr = new int[n];
        for (int i = 0; i < n; i++) {
            gr[i] = group[i] == -1 ? g++ : group[i];
        }
        List<Integer>[] itemAdj = new List[n];
        List<Integer>[] groupAdj = new List[g];
        for (int i = 0; i < n; i++) {
            itemAdj[i] = new ArrayList<>();
        }
        for (int i = 0; i < g; i++) {
            groupAdj[i] = new ArrayList<>();
        }
        int[] itemIn = new int[n];
        int[] groupIn = new int[g];
        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemAdj[b].add(i);
                itemIn[i]++;
                if (gr[b] != gr[i]) {
                    groupAdj[gr[b]].add(gr[i]);
                    groupIn[gr[i]]++;
                }
            }
        }
        int[] itemOrder = topo(itemAdj, itemIn, n);
        int[] groupOrder = topo(groupAdj, groupIn, g);
        if (itemOrder == null || groupOrder == null) {
            return new int[0];
        }
        List<Integer>[] bucket = new List[g];
        for (int i = 0; i < g; i++) {
            bucket[i] = new ArrayList<>();
        }
        for (int item : itemOrder) {
            bucket[gr[item]].add(item);
        }
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : bucket[grp]) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private int[] topo(List<Integer>[] adj, int[] indeg, int size) {
        int[] order = new int[size];
        int head = 0;
        int tail = 0;
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) {
                order[tail++] = i;
            }
        }
        while (head < tail) {
            int u = order[head++];
            for (int v : adj[u]) {
                if (--indeg[v] == 0) {
                    order[tail++] = v;
                }
            }
        }
        return tail == size ? order : null;
    }
}
