class Solution {
    public boolean isPalindrome(String s) {
        int length = s.length();
        if(length <= 1){
            return true;
        }
        int right = length - 1;
        int left = 0;
        s = s.toLowerCase();
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(s.charAt(left) == s.charAt(right)){
                right--;
                left++;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
