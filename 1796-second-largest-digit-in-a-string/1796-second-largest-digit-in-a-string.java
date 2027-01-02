class Solution {
    public int secondHighest(String s) {
        int secLar = -1;
        int lar = -1;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int d = c - '0';
                if(d > lar){
                secLar = lar;
                lar = d;
                }else if(d < lar && d > secLar){
                secLar = d;
                }
            }
        }
        return secLar;
    }
}