class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Set<Integer> visited = new HashSet<>();
        Stack<Integer> st = new Stack<>();
        st.push(0);
        while (!st.isEmpty()) {
            int r = st.pop();
            if (visited.contains(r)) continue;
            visited.add(r);
            for (int k : rooms.get(r)) if (!visited.contains(k)) st.push(k);
        }
        return visited.size() == rooms.size();
    }
}
