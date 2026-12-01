class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer>[] list = new List[nums.length + 1];

        for(int i : nums) { 
            map.put(i, map.getOrDefault(i, 0) + 1); 
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){

            if(list[entry.getValue()] == null) { 
                list[entry.getValue()] = new ArrayList<>(); 
            }

            list[entry.getValue()].add(entry.getKey()); 
        }

        int[] returnArray = new int[k]; 
        int j = 0;

        for(int i = list.length - 1; j < k; i --) { 

            if (list[i] == null) {
                continue;
            }
            for(int l : list[i]) {

                returnArray[j] = l;
                j++; 
            }
        }

        return returnArray; 

    }
}