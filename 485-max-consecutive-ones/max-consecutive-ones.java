class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l=0;
        int windo=0;
        int count=0;
        

        for(int r=0;r<nums.length;r++)
        {
            int read=nums[r];
            if(read==0)
            {
              count=0;
            }
            else{
                count++;
            }
          if(windo<count)
             windo=count;
        }
        return windo;
    }
}