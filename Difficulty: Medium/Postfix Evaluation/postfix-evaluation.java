class Solution {
    public int evaluatePostfix(String[] arr) {
        // code here
       Stack<Integer> st=new Stack<>();
              for(int i=0;i<arr.length;i++){
               String ch=arr[i];
               if(ch.equals("+")){
                   st.push(st.pop()+st.pop());
               }else if(ch.equals("-")){
                   int b=st.pop();
                   int a=st.pop();
                   st.push(a-b);
               }else if(ch.equals("*")){
                   st.push(st.pop()*st.pop());
               }else if(ch.equals("/")){
                   int b=st.pop();
                   int a=st.pop();
                   st.push(Math.floorDiv(a,b));
               }else if(ch.equals("^")){
                   int b=st.pop();
                   int a=st.pop();
                   st.push((int)Math.pow(a,b));
               }
               else{
                   st.push(Integer.parseInt(ch));
               }
              }
              return st.pop();
    }
}