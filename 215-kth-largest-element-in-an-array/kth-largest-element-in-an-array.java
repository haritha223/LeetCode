import java.util.Arrays;

class Solution {
    static int findKthLargest(int arr[], int k) {

        int n = arr.length;

        Arrays.sort(arr);

        return arr[n-k];
    }
}