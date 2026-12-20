class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int n= arr.length-1; 
        int d=arr[1]-arr[0];
        for(int i=0;i<n;i++){
            if(arr[i+1]-arr[i]!=d){
                return false;
            }
        }
        return true;
    }
}