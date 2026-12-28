class Solution {
    public int[] getStrongest(int[] arr, int k) {
        
        int n = arr.length;
        Arrays.sort(arr);       // [6,6,7,7,8,11]

        int centerIdx = (n-1)/2;        // (6-1)/2 = 5/2 = 2
        int center = arr[centerIdx];      // 7

        int left = 0;
        int right = n-1;

        int ans[] = new int[k];
        int idx = 0;

        while(left <= right){
            if(Math.abs(arr[left] - center) > Math.abs(arr[right] - center)){
                ans[idx] = arr[left];
                left++;
            }
            else{
                ans[idx] = arr[right];
                right--;
            }
            idx++;
            if(idx == k){
                break;      // we have the required elements in the ans array 
            }
        }
        return ans;
    }
}

/* Explanation
1. The question is bit confusing, however what we need to do is:
2. Find the center by sorting the array, the center is the (n-1)/2 element
3. Find the center element of the sorted array, and then we need the K strongest values, where the strongest values are the one's farthest from the center element which we picked.
4. We define an ans[] array of size k which will store the strongest k values
5. Now our input arr is already sorted in increasing order - we did it before finding the center element
6. So we use two pointers - left and right at the 2 extremes
7. While(left <= right), check if distance of left - center is > distance of right - center, if left distance is greater, add it to the ans array and move left pointer by 1: left++;
8. We check > and not >=, bcz if the distance from left and right are equal, then in that case, we will pick up the right element bcz in that case we need to pick the element with higher value
9. Once the idx reaches k, i.e. we have k elements in the ans array, stop - break
10. Return the ans[]
11. Time - O(nlogn)
12. Space - O(n) 
*/