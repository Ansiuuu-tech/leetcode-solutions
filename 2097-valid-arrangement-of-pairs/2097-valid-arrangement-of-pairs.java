class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        Map<Integer, ArrayDeque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            if (!adj.containsKey(u)) {
                adj.put(u, new ArrayDeque<>());
            }
            adj.get(u).add(v);

            if (!out.containsKey(u)) out.put(u, 0);
            out.put(u, out.get(u) + 1);

            if (!in.containsKey(v)) in.put(v, 0);
            in.put(v, in.get(v) + 1);
        }

        int start = pairs[0][0];

        for (Map.Entry<Integer, Integer> e : out.entrySet()) {
            int node = e.getKey();
            int o = e.getValue();
            int i = 0;

            if (in.containsKey(node)) i = in.get(node);

            if (o - i == 1) {
                start = node;
                break;
            }
        }

        int[][] ans = new int[n][2];
        int idx = n - 1;

        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        Integer prev = null;
        boolean hasPrev = false;

        while (!st.isEmpty()) {
            int curr = st.peek();

            if (adj.containsKey(curr) && !adj.get(curr).isEmpty()) {
                int next = adj.get(curr).pop();
                st.push(next);
            } else {
                st.pop();

                if (hasPrev) {
                    ans[idx--] = new int[]{curr, prev};
                }

                prev = curr;
                hasPrev = true;
            }
        }

        return ans;
    }
}