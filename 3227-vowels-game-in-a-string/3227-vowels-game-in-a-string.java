class Solution {
    public boolean doesAliceWin(String s) {
        for (char c : s.toCharArray()) {
            char l = Character.toLowerCase(c);
            if (l == 'a' || l == 'e' || l == 'i' || l == 'o' || l == 'u') return true;
        }
        return false;
    }
}
