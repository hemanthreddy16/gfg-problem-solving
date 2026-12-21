class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int n=arr.length;
        int maxi1=0;
        int maxi2=0;
        int c1=0;
        int c2=0;
        int maxi=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                c1++;
                c2=0;
                maxi1=Math.max(maxi1,c1);
            }else if(arr[i]==0){
                c2++;
                c1=0;
               
                maxi2=Math.max(maxi2,c2);
                
            }
            
            else{
                c1=0;
                c2=0;
                
            }
             maxi=Math.max(maxi1,maxi2);
            
            
        }

    return maxi;
}
}

