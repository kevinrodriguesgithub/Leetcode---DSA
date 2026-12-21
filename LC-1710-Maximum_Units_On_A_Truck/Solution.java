class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        
        // Sort by 2nd column as per descending order as we need to pick boxes with maximum units
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
    // [5, 10] [3, 9] [4, 7] [2, 5]

        long totalUnits = 0;
        for(int[] arr: boxTypes){
            if(arr[0] <= truckSize){
                totalUnits += (arr[0]*arr[1]);
            }
            else{
                totalUnits += (truckSize * arr[1]);
            }
            truckSize -= arr[0];
            if(truckSize < 0){
                break;
            }
        }
        return (int)totalUnits;
    }
}

/* Explanation
1. As we want to have maximum Units, so we should be picking the boxes which has more units in a box first
2. So we sort the 2d array boxTypes[][] as per descending order of column[1], i.e. as per 2nd column of the array which has maximum units
3. Now iterate over the boxTypes array, If the number of boxes available are <= the current truckSize available, we pick all the boxes, so total no of units from that array will be arr[0] * arr[1]
4. But, if the number of boxes avaialble are > current truckSize, then only the size remaining in the truckBox boxes can be picked, so the number of units would be truckSize * arr[1]
5. For each iteration as we have picked the boxes, subtract the number of boxes picked from the truckSize, and then check if the current truckSize < 0, if it's less than 0, it means the truckSize is full and we have picked the boxes that can fit, so break out from the loop
6. Finally, at the end return the total Units. 
7. Make sure to use long for counting totalUnits to avoid overflow and then convert it to int.
8. Time - O(nlogn) where n is the length of the boxTypes array
9. Space - O(1)
*/