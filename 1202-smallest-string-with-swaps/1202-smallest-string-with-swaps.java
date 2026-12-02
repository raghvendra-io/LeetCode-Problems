class Solution {

    List<List<Integer>> graph;
    boolean[] visited;

    public void dfs(int node, List<Integer> indices) {

        visited[node] = true;
        indices.add(node);

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {
                dfs(neighbor, indices);
            }
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {

            int a = pair.get(0);
            int b = pair.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        visited = new boolean[n];

        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, indices);

                for (int index : indices) {
                    chars.add(s.charAt(index));
                }

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {

                    result[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }
}
