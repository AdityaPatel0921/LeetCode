class Solution {
    public int[] sortedSquares(int[]arr) {
        int newArr[]  = new int[arr.length];
        for (int  i  =0; i<arr.length;i++){
             newArr[i] =  arr[i]* arr[i];
        }
        Arrays.sort(newArr);
         return newArr;
        
    }
}