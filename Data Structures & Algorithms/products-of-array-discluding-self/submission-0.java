class Solution {
    public int[] productExceptSelf(int[] nums) {
        int leftProduct = 1;
        int[] answer = new int[nums.length];
        for(int i =0; i<nums.length; i++){
            answer[i]= leftProduct;
            leftProduct *= nums[i];
        }
        int rightProduct = nums[nums.length-1];
        for(int i =1; i<nums.length; i++){
            answer[nums.length-1-i] *= rightProduct;
            rightProduct *= nums[nums.length-1-i];
        }
        return answer;
    }
}  
