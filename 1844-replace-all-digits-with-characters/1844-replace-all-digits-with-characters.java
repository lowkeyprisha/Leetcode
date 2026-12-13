class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            int n=Character.getNumericValue(s.charAt(i));
            int a=(int) s.charAt(i-1);
            char ch= (char)(a+n);
            arr[i] = (char)(a+n);
        }
        return new String(arr);
    }
}