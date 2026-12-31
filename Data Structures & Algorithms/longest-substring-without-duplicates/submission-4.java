class Solution {
    public int lengthOfLongestSubstring(String s) {


        char[] arr = s.toCharArray(); 

        if (arr.length == 0) {
            return 0;
        }

        if(arr.length == 1) {
            return 1;
        }

        int left = 0; 
        int right = 1; 
        int highestCount = 0; 
        Set<Character> dupes = new HashSet<>(); 

        if(arr[left] == arr[right]) {
            highestCount = 1;
        }

        dupes.add(arr[left]); 

        while(right < arr.length) {
            /*
            * Necessary check may not happen due to running 
            * out of length
            */

            if (dupes.contains(arr[right])){
                while(dupes.contains(arr[right])){
                    dupes.remove(arr[left]); 
                    left++; 
                }

                dupes.add(arr[right]);
            }

            else{
                dupes.add(arr[right]);
            }

            int count = right - left + 1; 

            if(count > highestCount) {
                highestCount = count; 
            }

            right++; 
        }

        return highestCount; 
    }
}
