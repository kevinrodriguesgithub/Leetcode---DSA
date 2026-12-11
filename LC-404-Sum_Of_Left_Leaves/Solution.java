/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        
        int sum [] = new int[1];
        dfs(root, sum);

        return sum[0];
    }

    public void dfs(TreeNode root, int sum[]){
        if(root == null){
            return;
        }

        if(root.left != null && root.left.left == null && root.left.right == null){
           sum[0] += root.left.val;
        }
        dfs(root.left, sum);
        dfs(root.right, sum);
    }
}

/* Explanation
1. We need to iterate over the tree in dfs manner and check if the root is a left leaf node i.e. Check if it is a left node and then check if it's a leaf node, if it is then add it's value to the total
2. The thing to be mindful is we are passing sum[] as an array, bcz if we pass it as a regular int, java's pass by value, won't make it available when we recursive call the dfs function and the final value will remain as 0
3. So in dfs function we pass the root node and the sum[] array. The length of sum[] array is 1
4. In dfs, check if current node is root, return
5. If not, then check if it's left exist, if it's left exists, check if the left node is a leaf node, we will use root.left.left == null && root.left.right == null, to check this
6. If it is a left leaf node, then add it's value to the total
7. Recursively, call the current root's left and right node
8. At the end, after iterating over the entire tree, our total would be in sum[0], return it as the answer
9. Time - O(n), every node is visited once
10. Space - O(h), where h is the height of the tree
*/