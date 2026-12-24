class Solution {
    public int bulbSwitch(int n) {
        // int[] arr = new int[n];
        // Arrays.fill(arr, 0);
        // int val = 1;
        // for(int i = 0; i < n; i++){
        //     int j = i;
        //     while(j < n){
        //         if(arr[j] == 0){
        //             arr[j] = 1;
        //         }else{
        //             arr[j] = 0;
        //         }
        //         j += val;
        //     }
        //     val++;
        // }
        // int count = 0;
        // for(int i = 0; i < arr.length; i++){
        //     if(arr[i] == 1){
        //         count++;
        //     }
        // }
        return (int) Math.sqrt(n);
    }
}