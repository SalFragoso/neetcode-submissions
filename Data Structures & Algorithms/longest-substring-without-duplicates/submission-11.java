class Solution {
    public int lengthOfLongestSubstring(String s) {


        char[] arr = s.toCharArray(); 

        int left = 0; 
        int right = 0; 
        int highestCount = 0; 
        Set<Character> dupes = new HashSet<>(); 

        while(right < arr.length) {
            /*
            * Necessary check may not happen due to running 
            * out of length
            */

            while(dupes.contains(arr[right])){
                dupes.remove(arr[left]); 
                left++; 
            }
            

            dupes.add(arr[right]);

            int count = right - left + 1; 

            if(count > highestCount) {
                highestCount = count; 
            }

            right++; 
        }

        return highestCount; 
    }
}
