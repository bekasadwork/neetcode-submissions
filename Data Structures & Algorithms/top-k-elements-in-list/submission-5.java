class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        List<Map.Entry<Integer, Integer>> bucket = new ArrayList<>(k);
        Map<Integer, Integer> cntMap = new HashMap<>();

        for(int num: nums) {
            cntMap.put(num, cntMap.getOrDefault(num, 0) + 1);
            // 1 -> 1, 2 -> 2, 3 -> 3
        }

        
        for(Map.Entry<Integer, Integer> entry: cntMap.entrySet()) {
            int j = 0;
            int len = bucket.size(); // 1
            while(j < len && bucket.get(j).getValue() >= entry.getValue()) {
                j++;
            }
            
            // int len = bucket.size();
            int i = len;
            for(; i > j; i--) {
                if(i == len) {
                    bucket.add(bucket.get(i - 1));
                } else {
                    bucket.set(i, bucket.get(i - 1));
                }
            }
            if(i == len) {
                bucket.add(entry);  // 1->1
            } else {
                bucket.set(i, entry);
            }
            
        }
        for(int i = 0; i < k; i++) {
            result[i] = bucket.get(i).getKey();
            // System.out.println(bucket.get(i));
        }


        return result;
    }
}
