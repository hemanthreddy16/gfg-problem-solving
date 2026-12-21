class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int i=0;
        int n=arr.length;
        for(int num:arr){
            if(num!=0){
                arr[i++]=num;
            }
        }
        while(i<n){
            arr[i]=0;
            i++;
        }
    }
}