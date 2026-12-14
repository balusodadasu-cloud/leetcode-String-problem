class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int zero=0;
        int maxcount=0;
        int wind=0;

        for(int r=0;r<nums.length;r++)
        {
            int read=nums[r];
            if(read==0)
            {
                zero++;
            }
            while(zero>k)
            {
                if(nums[l]==0)
                {
                    zero--;
                }
                l++;
            }
            wind=r-l+1;
            maxcount=Math.max(wind,maxcount);
        }
        return maxcount;
    }
}