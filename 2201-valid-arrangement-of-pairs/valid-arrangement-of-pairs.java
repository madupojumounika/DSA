class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for(int[] p : pairs){
            adj.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for(int node : degree.keySet()){
            if(degree.get(node) == 1){
                start = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        st.push(start);

        while(!st.isEmpty()){
            int node = st.peek();

            if(adj.containsKey(node) && !adj.get(node).isEmpty()){
                st.push(adj.get(node).remove(adj.get(node).size() - 1));
            }else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for(int i = 0; i < pairs.length; i++){
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}