class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w);
            if (sb.length() > s.length()) return false;
            if (!s.startsWith(sb.toString())) return false;
            if (sb.length() == s.length()) return true;
        }
        return false;
    }
}
