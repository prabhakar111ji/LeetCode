class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int sl = s.length();
        int tl = t.length();
        if (sl > tl) return false;
        int noRep = 0;
        int oneRep = 0;
        for (int j = 0; j < tl; j++) {
            char c = t.charAt(j);
            if (oneRep < sl && s.charAt(oneRep) == c) {
                oneRep++;
            }
            if (noRep < sl) {
                oneRep = Math.max(oneRep, noRep + 1);
            }
            if (noRep < sl && s.charAt(noRep) == c) {
                noRep++;
            }
            if (oneRep == sl) {
                return true;
            }
        }
        return oneRep == sl;
    }
}
