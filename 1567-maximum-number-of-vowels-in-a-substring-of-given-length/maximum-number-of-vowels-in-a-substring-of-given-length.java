class Solution {
    public int maxVowels(String s, int k) {
        int l=0;
        int windoVow=0;
        int maxCoun=0;

        for(int r=0;r<s.length();r++)
        {
            char reChar=s.charAt(r);

            if(reChar=='a' ||reChar=='e'|| reChar=='i' || reChar=='o' ||reChar=='u')
            {
                windoVow++;
            }
            if(r-l+1>=k)
            {
                maxCoun=Math.max(maxCoun,windoVow);
                char leftch=s.charAt(l);
                if(leftch=='a' ||leftch=='e'|| leftch=='i' || leftch=='o' ||leftch=='u')
                {
                  windoVow--;
                }
                l++;

            }
        }
        return maxCoun;
    }
}