class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Integer, String> map = new HashMap<>();
        map.put(2, "abc");    
        map.put(3, "def");    
        map.put(4, "ghi");    
        map.put(5, "jkl");    
        map.put(6, "mno");    
        map.put(7, "pqrs");    
        map.put(8, "tuv");    
        map.put(9, "wxyz");    
        List<String> res = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        for(int i=0; i<digits.length(); i++){
            int digit = digits.charAt(i) - '0';
            temp.add(map.get(digit));
        }
        StringBuilder s = new StringBuilder();
        recursion(0, temp, res, s);
        return res;
    }

    private void recursion(int i, List<String> str, List<String> res, StringBuilder s) {
        if(i == str.size()) {
            res.add(s.toString());
            return;
        }
        
        for (int j = 0; j < str.get(i).length(); j++) {

            s.append(str.get(i).charAt(j));

            recursion(i + 1, str, res, s);

            s.setLength(s.length() - 1);
        }
    }
}