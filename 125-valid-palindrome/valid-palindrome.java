class Solution {
    public boolean isPalindrome(String s) {

        String s1 = s.toLowerCase();
        s1=s1.replaceAll("[^a-z0-9]", "");
        String s3 = "";

        for (int i = s1.length() - 1; i >= 0; i--) {
            s3 = s3 + s1.charAt(i);
        }

        return s1.equals(s3);
    }
}