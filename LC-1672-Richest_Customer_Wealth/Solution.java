class Solution {
    public int maximumWealth(int[][] accounts) {
        
        int m = accounts.length;
        int n = accounts[0].length;
        int maxWealth = 0;

        for(int i=0;i<m;i++){
            int total = 0;
            for(int j=0;j<n;j++){
                total += accounts[i][j]; 
            }
            maxWealth = Math.max(total, maxWealth);
        }
        return maxWealth;
    }
}
/* Explanation
1. Number of rows are the number of customers - Each row corresponds to a customer
2. The number of columns correspond to the bank account each customer has
3. We need to find total of every column for each customer
4. The customer for which we get the maximum total is the winner and is the richest customer
5. Time - O(m*n)
6. Space - O(1)
*/