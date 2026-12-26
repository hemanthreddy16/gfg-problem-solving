class Solution {
    public void deleteMid(Stack<Integer> s) {
        // code here
        int mid=s.size()/2;
        solve(s,mid);
    }
    private void solve(Stack<Integer> s,int mid){
        if(s.isEmpty()){
            return;
        }
        if(mid==0){
            s.pop();
            return;
        }
        int temp=s.pop();
        solve(s,mid-1);
        s.push(temp);
    }
}