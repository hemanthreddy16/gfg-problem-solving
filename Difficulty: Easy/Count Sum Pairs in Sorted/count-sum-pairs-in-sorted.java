class Solution {
    int countPairs(int arr[], int target) {
        Arrays.sort(arr);

        int c = 0;
        int left = 0;
        int right = arr.length - 1;

        while(left < right) {
            int sum = arr[left] + arr[right];

            if(sum < target) {
                left++;
            }
            else if(sum > target) {
                right--;
            }
            else {
                int j = right;

                while(j > left && arr[left] + arr[j] == target) {
                    c++;
                    j--;
                }

                left++;
            }
        }
        return c;
    }
}