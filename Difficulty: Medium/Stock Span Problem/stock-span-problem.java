class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            a.add(1);
        }

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }

            if (!s.isEmpty()) {
                a.set(i, i - s.peek());
            } else {
                a.set(i, i + 1);
            }

            s.push(i);
        }

        return a;
    }
}