class Solution {
    public int trap(int[] arr) {
        int i=0,j=arr.length-1;
        int lmax=0,rmax=0;
        int sum=0;
        while(i<j){
            if(arr[i]<=arr[j]){
                if(arr[i]>lmax) lmax=arr[i];
                else sum+=lmax-arr[i];
                i++;
            }
            else{
                if(arr[j]>rmax) rmax=arr[j];
                else sum+=rmax-arr[j];
                j--;
            }
        }
        return sum;
    }
}