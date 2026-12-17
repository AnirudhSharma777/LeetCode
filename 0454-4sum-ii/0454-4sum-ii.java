class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int n = nums1.length;
        HashMap<Integer,Integer> hm = new HashMap<>();

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                int sum = nums1[i] + nums2[j];
                hm.put(sum,hm.getOrDefault(sum,0)+1);
            }
        }

        int cnt = 0;

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                int temp = nums3[i] + nums4[j];
                if(hm.containsKey(-temp)){
                    cnt += hm.get(-temp);
                }
            }
        }


        return cnt;
    }
}