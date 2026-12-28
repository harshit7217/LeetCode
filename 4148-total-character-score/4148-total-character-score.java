class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : word.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int res = 0;
        for(int i=0; i<chars.length(); i++){
            int limit = limits[i];
            int freq = map.get(chars.charAt(i)) == null ? 0 : map.get(chars.charAt(i));
            if(limit != 0){
                res += freq >= limit ? limit : freq;
            }
        }

        return res;
    }
}