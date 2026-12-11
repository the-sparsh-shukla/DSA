class SmallestInfiniteSet {
    private TreeSet<Integer> available = new TreeSet<>();
    private int next = 1;
    public SmallestInfiniteSet() {}
    public int popSmallest() {
        if (!available.isEmpty()) return available.pollFirst();
        return next++;
    }
    public void addBack(int num) {
        if (num < next) available.add(num);
    }
}
