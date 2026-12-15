class Solution {
    public int maxProfit(int[] prices) {
      
        int res = 0;
        int n = prices.length;
        for(int i = 0;i < n;i++)
        {
              int leftMin = prices[i];
              int rightMax = 0;
            for(int j = 0; j < i;j++)
            {
               leftMin = Math.min(leftMin, prices[j]);
            }
            for(int j = i + 1; j < n;j++)
            {
                rightMax = Math.max(rightMax, prices[j]);
            }
            if(rightMax > leftMin)
            {
                System.out.println(rightMax);
                res = Math.max(res,rightMax - leftMin);
            }        
        }
        return res;
    }
}
