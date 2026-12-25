class SpecialStack {
    Stack<Integer> st;
    Stack<Integer> maxst;
    public SpecialStack() {
        // Define Stack
        st=new Stack<>();
        maxst=new Stack<>();
    }

    public void push(int x) {
        // Add an element to the top of Stack
        st.push(x);
        if(maxst.isEmpty()){
            maxst.push(x);
            
        }else{
            maxst.push(Math.max(maxst.peek(),x));
        }
    }

    public void pop() {
        // Remove the top element from the Stack
        if(!st.isEmpty()){
            st.pop();
            maxst.pop();
        }
    }

    public int peek() {
        // Returns top element of the Stack
        if(!st.isEmpty()){
            return st.peek();
        }else{
            return -1;
        }
    }

    boolean isEmpty() {
        // Check if the stack is empty
        if(!st.isEmpty()){
            return false;
        }else{
            return true;
        }
    }

    public int getMax() {
        // Finds maximum element of Stack
        if(!maxst.isEmpty()){
            return maxst.peek();
        }else{
            return -1;
        }
    }
}