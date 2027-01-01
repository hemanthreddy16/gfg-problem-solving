class Solution {
    public int firstSearch(int[] arr, int k) {
        // Code Here
        return search(arr,0,arr.length-1,k);
    }
    public int search(int arr[],int low,int high,int k){
        if(low>high){
            return -1;
        }
        int mid=low+(high-low)/2;
        if(arr[mid]==k){
            int ans=search(arr,low,mid-1,k);
            if(ans==-1){
            return mid;
        }
        return ans;
        }
        if(arr[mid]>k){
            return search(arr,low,mid-1,k);
        } else{
            return search(arr,mid+1,high,k);
        }
    }
}