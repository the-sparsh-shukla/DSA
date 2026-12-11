class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> r = new LinkedList<>(), d = new LinkedList<>();
        for (int i = 0; i < senate.length(); i++) {
            if (senate.charAt(i) == 'R') r.offer(i); else d.offer(i);
        }
        while (!r.isEmpty() && !d.isEmpty()) {
            int ri = r.poll(), di = d.poll();
            if (ri < di) r.offer(ri + senate.length());
            else d.offer(di + senate.length());
        }
        return r.isEmpty() ? "Dire" : "Radiant";
    }
}
