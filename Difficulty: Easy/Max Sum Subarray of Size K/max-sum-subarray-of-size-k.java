class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n=arr.length;
        int sum=0;
        for(int i=0;i<k;i++){
           sum+=arr[i];
       }
       int ans=sum;
       for(int i=k;i<n;i++){
           sum=sum+arr[i]-arr[i-k];
           ans=Math.max(ans,sum);
       }
       return ans;
       
        
    }
}
