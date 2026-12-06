
class Solution {

    private List<Integer> findEulerianPath(
            int source,
            Map<Integer, List<Integer>> adj) {

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(source);

        while (!stack.isEmpty()) {

            int current = stack.peek();

            if (adj.containsKey(current) && !adj.get(current).isEmpty()) {

                int next = adj.get(current).remove(
                        adj.get(current).size() - 1);

                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        return path;
    }

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {

            int from = pair[0];
            int to = pair[1];

            adj.computeIfAbsent(from, k -> new ArrayList<>()).add(to);

            outDegree.put(from, outDegree.getOrDefault(from, 0) + 1);
            inDegree.put(to, inDegree.getOrDefault(to, 0) + 1);
        }

        int source = pairs[0][0];

        for (int vertex : outDegree.keySet()) {

            int out = outDegree.getOrDefault(vertex, 0);
            int in = inDegree.getOrDefault(vertex, 0);

            if (out - in == 1) {
                source = vertex;
                break;
            }
        }

        List<Integer> path = findEulerianPath(source, adj);

        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            answer[i][0] = path.get(i);
            answer[i][1] = path.get(i + 1);
        }

        return answer;
    }
}
