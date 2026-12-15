class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] days = new int[temperatures.length];
        for(int i = 0;i < temperatures.length;i++)
        {
            for(int j = i + 1; j < temperatures.length;j++)
            {
                if(temperatures[i] < temperatures[j])
                {
                    days[i] = j - i;
                    break;
                }
                else if(temperatures[i] < temperatures[j] && j == temperatures.length - 1)
                {
                    days[i] = 0;
                    break;
                }
            }
        }
        return days;
    }
}
