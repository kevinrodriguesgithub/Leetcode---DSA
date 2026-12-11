class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;

        long leftSum[] = new long[n];
        long rightSum[] = new long[n];

        long left = 0;
        for(int i=0;i<n;i++){
            left += nums[i];
            leftSum[i] = left;
        }           // [2, 7, 10, 19, 24, 27]

        long right = 0;
        for(int i=n-1;i>=0;i--){
            right += nums[i];
            rightSum[i] = right;
        }           // [27, 25, 20, 17, 8, 3]

        int minIndex = Integer.MAX_VALUE;
        long minDiff = Long.MAX_VALUE;       
        for(int i=0;i<n;i++){
            long startAvg = leftSum[i] / (i+1);
            long endAvg = i == (n-1) ? 0 : rightSum[i+1] / (n-i-1);

            long diff = Math.abs(startAvg - endAvg);
            if(diff < minDiff){
                minDiff = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}

/* Explanation
1. We can prefix sum approach, as we need to find the avg from the start as well as end
2. Maintain a leftSum array which stores the prefix sum's of elements from the left side
3. Similarly, maintain a rightSum array which stores the sum of elements from the right side
4. As we need the minimumDiff and the minimumIndex, Declare minIndex and initialize it to MAX_VALUE, similarly decalre minDiff and initialize it to MAX_VALUE
5. Now leftAvg would be leftSum[i] / (i+1)
and rightAvg would be rightSum[i] / (n-i-1), but be mindful of the end position, as when 'i' would be at the end i.e. (n-1), then rightSum would be 0 as there are no elements on the right
6. Calculate the absolute difference between leftAvg and rightAvg
7. If the diff < minDiff, then update the minDiff and assign the current 'i' value to minIndex
8. Finally return the minIndex
9. Declare the leftSum[], rightSum[], left, right, minDiff as long as int can cause overflow as per the constraints.
10. Time - O(n)
11. Space - O(n)
*/