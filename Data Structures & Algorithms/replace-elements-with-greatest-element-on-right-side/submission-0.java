class Solution {
    public int[] replaceElements(int[] arr) {

        int max = 0;
        int index = 0;
        int j;
        for(int i = 1; i< arr.length; i++){
            max = arr[i];
            for(j = i + 1; j < arr.length; j++){
                if(max < arr[j]){
                    max = arr[j];
                }
            }
            arr[index] = max;
            index++;
            max = 0;
        }
        arr[index] = -1;
        return arr;
    }
}