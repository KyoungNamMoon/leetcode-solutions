class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        Map<Integer, Long> minPrice = new HashMap<>();
        long result = Long.MIN_VALUE;
        
        for (int j = 0; j < n; j++) {
            if (minPrice.containsKey(nums[j] - k)) {
                result = Math.max(result, prefix[j + 1] - minPrice.get(nums[j] - k));
            }
            if (minPrice.containsKey(nums[j] + k)) {
                result = Math.max(result, prefix[j + 1] - minPrice.get(nums[j] + k));
            }    
            minPrice.merge(nums[j], prefix[j], Math::min);
        }
        return result == Long.MIN_VALUE ? 0 : result;
       

        //(1) There might be multiful of same number but I find search for a number that matches with the k 
        //I only find the first number. I can't think the solution for this problem.
        //Solution은 j 기준으면 뒤를 보면서 i 을 찾음 그리고 prefix[i]의 최소값을 저장함 이러면 여러번나와도 상관없음. 

    }
}