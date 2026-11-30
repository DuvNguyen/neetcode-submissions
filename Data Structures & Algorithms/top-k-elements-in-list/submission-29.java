class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> seen = new HashMap<>();

    for(int num : nums) {
      seen.put(num, seen.getOrDefault(num, 0) + 1);
    }

    // iterate through the keyset
    List<Integer>[] bucket = new List[nums.length + 1];
    

    // {1 : 1, 2 : 2, 3 : 3}
    for(int key : seen.keySet()) {
      int freq = seen.get(key);
      
      if(bucket[freq] == null) {
        bucket[freq] = new ArrayList<>();
      }
    
      bucket[freq].add(key);
    }

    int idx = 0;
    int[] res = new int[k];
    for(int i = bucket.length - 1; i >= 0; i--) {
      if(bucket[i] != null) {
        for(int num : bucket[i]) {
          res[idx++] = num;
          if(idx == k) {
            return res;
          }
        }
      }
     }

    return new int[]{};
    }
}
