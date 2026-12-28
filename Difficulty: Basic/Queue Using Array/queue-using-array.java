class myQueue {
    int[] arr;
    int front;
    int rear;
    int size;
    int n;

    // Constructor
    public myQueue(int n) {
        arr = new int[n];
        this.n = n;
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == n;
    }

    public void enqueue(int x) {
        if(isFull()) {
            return;
        }

        rear = (rear + 1) % n;
        arr[rear] = x;
        size++;
    }

    public void dequeue() {
        if(isEmpty()) {
            return;
        }

        front = (front + 1) % n;
        size--;
    }

    public int getFront() {
        if(isEmpty()) {
            return -1;
        }
        return arr[front];
    }

    public int getRear() {
        if(isEmpty()) {
            return -1;
        }
        return arr[rear];
    }
}
