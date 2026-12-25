class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        if (presses == 0) return 1;
        else if (n == 1) return 2;
        else if (n == 2) return presses == 1 ? 3 : 4;
        else if (presses == 1) return 4;

        return presses == 2 ? 7 : 8;
    }
}