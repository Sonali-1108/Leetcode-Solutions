class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!Character.isDigit(ch)){
                continue;
            }
        int digit = Character.getNumericValue(ch);
if(digit>first){
second = first; 
first = digit;
}
else if(digit < first && digit > second){
        second = digit;
        }
        }
            return second;
        }
    }
