class Solution {
    public boolean isPalindrome(String s) {
        int length = s.length();
        if(length <= 1){
            return true;
        }
        int right = length - 1;
        int left = 0;
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left)) == Character.toLowerCase(s.charAt(right))){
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
