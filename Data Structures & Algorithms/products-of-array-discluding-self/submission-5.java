class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int prod = 1;
        int[] res = new int[n];
        for(int i = 0; i < nums.length;i++){
            prod = 1;
            for(int j = 0;j < nums.length;j++){
                if(i != j){
                    prod = prod * nums[j];
                }
            }
            res[i] = prod;
            
        }
        return res;
    }
}  
