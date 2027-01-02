class Solution {
    public int secondHighest(String s) {
        int large  = -1, second = -1;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > large){
                    second = large;
                    large = num;
                }
                else if(num > second && num < large) second = num;
            }
        }
        return second;
    }
}