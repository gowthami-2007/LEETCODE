public class Leetcode1929 {
    class Solution {
    public int[] getConcatenation(int[] nums) {
      int n = nums.length;
      int j =2*n;
      int[] ans = new int[j];
      for(int i = 0; i<n ;i++) {
        ans[i] = nums[i];
        ans[i+n] = nums[i];
      }
     return ans;  
    }
}
}
