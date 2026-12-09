class Solution {
    public int firstMatchingIndex(String s) {
        
        int n = s.length();
        int start = 0, end = n-1;

        while(start <= end){
            if(s.charAt(start) == s.charAt(end)){
                return start;
            }
            start++;
            end--;
        }
        return -1;
    }
}

/* Explanation
1. We find the length of the String s, have two pointers - start and end
2. We need to check if 1st char of string is equal to last char; or 2nd char is equal to 2nd last char...and so on until we find it
3. Iterate while loop until start <= end
4. Check if chartAt(start) == charAt(end), the moment we find they are equal, return the smaller index i.e. start
5. If we don't find, continue by incrementing start and decrementing end
6. After the end of while loop, if we didn't find any chars which were equal from both sides, then return -1
7. Time - O(n)
8. Space - O(1)
*/