class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        
        int n = target.length;

        Map<Integer, Integer> map = new HashMap<>();
        for(int num: arr){
            map.put(num, map.getOrDefault(num, 0) +1);
        }

        for(int num: target){
            if(!map.containsKey(num)){
                return false;
            }
            else{
                map.put(num, map.get(num) -1);
            }

            if(map.get(num) == 0){
                map.remove(num);
            }
        }

        return map.size() == 0;
    }
}

/* Explanation
1. As per the constraint, the size of arr and target are equal
2. All the elements from arr should be present in target, only then it is likely that we can achieve the goal to make two arrays equal
3. Initial intuition is to solve using HashSet, and check if all the elements present in arr and target are the same
4. But both the arrays can differ based on the frequency of the elements as well
5. So, here we can use two different hashmaps, one for storing elements and their frequencies for arr and another map for target
6. To further optimize, we can use just one single hashmap
7. Store elements along with their frequencies in map for arr
8. Then, while iterating over elements of target, if any element from target is not present in map (exisiting elements from arr), immediately return false
9. If the element is present, reduce it's frequency, if the frequency of that elements becomes zero, remove that element from the map
10. Finally at the end the map size should be zero, if the elements along with their frequencies of both arr and target are equal
11. Time - O(n)
12. Space - O(n)
*/