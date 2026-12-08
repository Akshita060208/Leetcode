class Solution {
    public int minimumAverageDifference(int[] nums) {
      long total = 0;
      for (int num : nums) {
        total+= num;
      }

      long leftsum =0;
      long minDiff = Long.MAX_VALUE;
      int answer=0;
      int n = nums.length;

      for (int i = 0; i <  n; i++){
        leftsum += nums[i];

        long leftAvg = leftsum/(i+1);
        long right = n-i-1;
        long rightAvg= right == 0 ? 0 : (total -leftsum)/right;

        long Diff= Math.abs(leftAvg-rightAvg);

        if(Diff <minDiff){
            minDiff = Diff;
            answer = i;
        }
      }
      return answer;
    }
}