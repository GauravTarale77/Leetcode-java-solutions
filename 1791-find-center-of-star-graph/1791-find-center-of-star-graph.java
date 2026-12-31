class Solution {
    public int findCenter(int[][] edges) {
        int count = 0;
        HashMap<Integer, Integer> ans = new HashMap<>();
        for(int[] arr : edges){
            for(int i = 0; i < arr.length; i++){
                ans.put(arr[i], ans.getOrDefault(arr[i], 0)+ 1);
            }
            count++;
            if(count == 3){
                break;
            }
        }
        for(int[] arr : edges){
            for(int i = 0; i < arr.length; i++){
                if(ans.get(arr[i]) > 1){
                    return arr[i];
                }
            }
        }
        return 0;
    }
}