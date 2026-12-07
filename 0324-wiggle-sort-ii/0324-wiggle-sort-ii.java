class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int mid = ans(nums,(n+1)/2);
        int left = 0, right = n-1 , i = 0;
        while(i <= right){
            int idx = (1 + 2 * i) % (n | 1);
            if (nums[idx] > mid) {
                int temp = nums[idx];
                nums[idx] = nums[(1 + 2 * left) % (n | 1)];
                nums[(1 + 2 * left) % (n | 1)] = temp;
                left++;
                i++;
            }
            else if (nums[idx] < mid) {
                int temp = nums[idx];
                nums[idx] = nums[(1 + 2 * right) % (n | 1)];
                nums[(1 + 2 * right) % (n | 1)] = temp;
                right--;
            }
            else i++;
        }
    }
    public int ans(int[] nums, int k) {
        int[] arr = nums.clone();
        Arrays.sort(arr);
        return arr[arr.length - k];
    }
}