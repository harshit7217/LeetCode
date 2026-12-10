class Solution {
    public int myAtoi(String s) {
        long result = 0;
        boolean isDigitCome = false;
        boolean isMinus = false;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == ' ' && !isDigitCome){
                continue;
            }else if(s.charAt(i) == '+' || s.charAt(i) == '-') {
                if(s.charAt(i) == '-'){
                    isMinus = true;
                }
                if(isDigitCome) return (int) result;
                isDigitCome = true;
            }else if(s.charAt(i) == 0 && !isDigitCome){
                continue;
            }else if(Character.isDigit(s.charAt(i))){
                if(!isMinus){
                    result = result * 10 + Character.getNumericValue(s.charAt(i));
                    if(result >= Integer.MAX_VALUE){
                        return Integer.MAX_VALUE;
                    }
                }else {
                    result = result * 10 - Character.getNumericValue(s.charAt(i));
                    if(result < Integer.MIN_VALUE){
                        return Integer.MIN_VALUE;
                    }
                }
                isDigitCome = true;   
            }else {
                return (int) result;
            }
        }
        return (int) result;
    }
}