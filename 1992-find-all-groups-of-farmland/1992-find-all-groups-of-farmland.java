class Solution {

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int bottom = i;
                    int right = j;

                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    ans.add(new int[]{
                        i, j, bottom, right
                    });

                    for (int r = i; r <= bottom; r++) {
                        for (int c = j; c <= right; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
