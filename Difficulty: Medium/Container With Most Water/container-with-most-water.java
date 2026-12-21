class Solution {
    public int maxWater(int arr[]) {
        // Code Here
        int n=arr.length;
        int l=0;
        int r=n-1;
        int ans=0;
        while(l<r){
            int area=(r-l)*Math.min(arr[l],arr[r]);
            ans=Math.max(area,ans);
            if(arr[l]<arr[r]){
                l++;
            }else{
                r--;
            }
            
        }
        return ans;
    }
}