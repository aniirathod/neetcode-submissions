class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> val_1 = new HashMap<>();
        HashMap<Character, Integer> val_2 = new HashMap<>();
        for(int i=0; i <= s.length()-1; i++){
                val_1.put(s.charAt(i), val_1.getOrDefault(s.charAt(i), 0) + 1);
                val_2.put(t.charAt(i), val_2.getOrDefault(t.charAt(i), 0) + 1);
        } 

        

        return val_1.equals(val_2);
    }
}
