class Solution {
    public String kthDistinct(String[] arr, int k) {

        if(arr.length == 1)
            return arr[0];

        Map<String, Integer> map = new HashMap<>();

        for(String s: arr)
            map.put(s, map.getOrDefault(s, 0) +1);
        
        for(String s: arr){
            if(map.get(s) == 1)
                k--;
            if(k == 0)
                return s;
        }
        return "";
    }
}

/* Explanation
1. We need to find the kth distinct from the array
2. Use a HashMap to count the occurence of each string
3. Now iterate over the input array once again, and for every string check if it's count in the map == 1, if it is that means this string is unique, so reduce the value of k i.e. k--
4. We reduce value of k, bcz we found one unique occurence, but our goal is to find the kth unique string, so we reduce the value of k
5. Now when k becomes 0, that means the string which we are at right now is the kth unique string
6. After iterating over the input array if k doesn't become 0, it means we didn't find enough distinct strings
7. In that case, return "" outside the loop
8. Time - O(n)
9. Space - O(n)
*/