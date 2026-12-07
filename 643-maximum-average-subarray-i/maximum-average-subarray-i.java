class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0;
		int windowSum=0;
		int maxSum = Integer.MIN_VALUE;

        if(nums.length == 1)
        {
            return nums[0];
        }
		
		for(int r = 0; 
				r < nums.length;
				r++)
		{
			windowSum = windowSum + nums[r];
			
			if( r - l + 1 >= k)
			{
                maxSum = Math.max(maxSum, windowSum);
				windowSum = windowSum - nums[l];	
				l++;
			}			
		}
		
		return (double)maxSum / k;
    }
}