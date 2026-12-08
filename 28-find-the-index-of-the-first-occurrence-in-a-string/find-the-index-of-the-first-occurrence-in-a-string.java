class Solution {
    public int strStr(String haystack, String needle) {
        int len1= haystack.length();
        int len2 = needle.length();
        int diff = len1 - len2;
        for(int i = 0; i<= diff ; i++){
            int j =0;
            while(j<len2 && haystack.charAt(i+j) == needle.charAt(j)){
                j++;
            }
            if (j== len2){
                return i;
            }
        }
        return -1;
    }
}