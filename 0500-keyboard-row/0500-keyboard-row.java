class Solution {
    public String[] findWords(String[] words) {
    String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        List<String> result = new ArrayList<>();

        for (String word : words) {
            String lower = word.toLowerCase();
            boolean r1 = true, r2 = true, r3 = true;
            for (int i = 0; i < lower.length(); i++) {
                String ch = String.valueOf(lower.charAt(i));
                if (!row1.contains(ch)) r1 = false;
                if (!row2.contains(ch)) r2 = false;
                if (!row3.contains(ch)) r3 = false;
            }
            if(r1||r2||r3){
                result.add(word);
            }
        }
            return result.toArray(new String[0]);
      
    }
}