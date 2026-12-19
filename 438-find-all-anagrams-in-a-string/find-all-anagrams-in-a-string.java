class Solution {
    public List<Integer> findAnagrams(String s, String p) {
         List<Integer> result = new ArrayList<>();

        int k = p.length();

        if(k > s.length()) {
            return result;
        }

        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for(int i = 0; i < k; i++) {
            arr1[p.charAt(i) - 'a']++;
            arr2[s.charAt(i) - 'a']++;
        }

        if(Arrays.equals(arr1, arr2)) {
            result.add(0);
        }

        for(int right = k; right < s.length(); right++) {

            arr2[s.charAt(right) - 'a']++;

            arr2[s.charAt(right-k) - 'a']--;

            if(Arrays.equals(arr1, arr2)) {
                result.add(right-k+1);
            }
        }

        return result;
    }
}