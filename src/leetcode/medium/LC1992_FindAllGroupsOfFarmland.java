package leetcode.medium;

import java.util.*;

public class LC1992_FindAllGroupsOfFarmland {
    public static void main(String[] args) {
        LC1992_FindAllGroupsOfFarmland lc = new LC1992_FindAllGroupsOfFarmland();

        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};

        int[][] ans = lc.findFarmland(land);

        for(int[] a : ans){
            System.out.println(Arrays.toString(a));
        }
    }

//  Time Complexity - O(m x n)
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    while (c + 1 < n && land[i][c + 1] == 1) {
                        c++;
                    }

                    while (r + 1 < m && land[r + 1][j] == 1) {
                        r++;
                    }

                    ans.add(new int[]{i, j, r, c});

                    for (int x = i; x <= r; x++) {
                        for (int y = j; y <= c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
