class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) return false;
        Map<Character, String> m1 = new HashMap<>();
        Map<String, Character> m2 = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i); String w = words[i];
            if (m1.containsKey(c) && !m1.get(c).equals(w)) return false;
            if (m2.containsKey(w) && m2.get(w) != c) return false;
            m1.put(c, w); m2.put(w, c);
        }
        return true;
    }
}
