class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        int start = 0;
        int end = n - k;

        while(start < end){
            int mid = start + (end - start) / 2;
            if((x-arr[mid]) > (arr[mid + k] - x)){
                start = mid + 1;
            }
            else{
                end = mid;
            }
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = start; i<start+k; i++){
            ans.add(arr[i]);
        }

        return ans;
    }
}