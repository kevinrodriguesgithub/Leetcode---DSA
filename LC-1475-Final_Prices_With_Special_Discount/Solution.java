class Solution {
    public int[] finalPrices(int[] prices) {

    // Monotonic Stack (Strictly increasing or decreasing) - O(n)
    /*    int n = prices.length;
        int ans [] = new int[n];

        for(int i=0;i<n;i++){
            ans[i] = prices[i];
        }       // [8, 4, 6, 2, 3]

        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && prices[i] <= prices[stack.peek()]){
                int idx = stack.pop();
                ans[idx] = ans[idx] - prices[i]; 
            }
            stack.push(i);  // Stack maintains indexes
        }

        return ans;     */
    
    // Using stack - O(n) -

        int n = prices.length;
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek() > prices[i]){
                stack.pop();
            }
            if(!stack.isEmpty() && stack.peek() <= prices[i]){
                int sub = stack.peek();
                stack.push(prices[i]);
                prices[i] = prices[i] - sub;
            }
            else{
                stack.push(prices[i]);
            }
        }
        return prices;

    // Brute force - O(n^2)  
    /*    int n = prices.length;
        int ans[] = new int[n];

        for(int i=0;i<n;i++){
            ans[i] = prices[i];     // initialize with original prices
        }

        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(prices[j] <= prices[i]){
                    ans[i] = prices[i] - prices[j];
                    break;
                }
            }
        }
        return ans;     */
    }
}

/* Explanation
1. As we need to find the first element which has it's price <= current element prices and if it is, then offer that price as the discount
2. For brute force, we can start from i=0 and check it with every element after it, once we found such element whose price <= current element's price, we subtract and update the prices and break
3. Then check for the next element
4. But it's O(n^2)

5. Better solution is using Stack
6. We start from the end and at each position we will check if the top of the stack <= current ele, if it is, then offer the discount
7. If it's not, then simply move on and keep the price same
8. Also, we need to add current element's value before updating the discount to the stack, as this value can be a potential discount for previous elements, so add it to stack and then perform the discount subtraction
9. We also need to check if the top of the stack is > current element, if it is, then simply keep popping those larger elements as the current element is the smallest and will be used for further iteration. Remember we are iterating from right to left.
10. For clear understanding of above point and why that while() loop is required, use these examples: 
Eg 1: prices=[8,4,6,2,3] and Eg 2: prices=[8,6,2,3]
11. Finally at the end of for loop, the prices[i] where discount was applicable would have been updated
12. Time - O(n)
13. Space - O(n)
*/