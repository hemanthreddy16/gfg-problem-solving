class MyQueue {
    int arr[];
    int front;
    int rear;
    int size;
    int n;

    // Constructor
    public MyQueue(int n) {
        arr=new int[n];
        this.n=n;
        front=0;
        rear=-1;
        size=0;
        
        // code here
        
    }

    public boolean isEmpty() {
        return size==0;
        // code here
        
    }

    public boolean isFull() {
        return size==n;
        // code here
        
    }

    public void enqueue(int x) {
        if (isFull()) {
            return;
        }
       

               rear = (rear + 1)%n ;
               arr[rear] = x;
               size++;
               
           }
        // code here
        
    

    public void dequeue() {
        if (isEmpty()) {
            return;
        }
        
                front = (front + 1)%n ;
                size--;
                
        // code here
        
    }

    public int getFront() {
        if(isEmpty()) {
                    return -1;
                }
                return arr[front];
        // code here
        
    }

    public int getRear() {
        if(isEmpty()) {
                   return -1;
               }
               return arr[rear];
        // code here
        
    }
}