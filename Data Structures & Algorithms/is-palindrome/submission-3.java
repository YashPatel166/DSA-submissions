class Solution {
    public boolean isPalindrome(String s) {
        String result = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        char[] arr = result.toCharArray();
        System.out.println(result);
        int n = arr.length - 1;
        for(int i = 0; i < arr.length/2;i++)
        {

            if(arr[i] != arr[n])
            {
                return false;
            }
            n--;
        }
        return true;
    }
}
