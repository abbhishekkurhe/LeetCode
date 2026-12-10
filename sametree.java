import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static TreeNode createTree() {

        System.out.print("Enter node value (-1 for NULL): ");
        int val = sc.nextInt();

        if (val == -1) {
            return null;
        }

        TreeNode root = new TreeNode(val);

        System.out.println("Enter left child of " + val);
        root.left = createTree();

        System.out.println("Enter right child of " + val);
        root.right = createTree();

        return root;
    }

    static boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {

        System.out.println("Create First Tree:");
        TreeNode p = createTree();

        System.out.println("\nCreate Second Tree:");
        TreeNode q = createTree();

        if (isSameTree(p, q)) {
            System.out.println("Both trees are SAME");
        } else {
            System.out.println("Both trees are NOT SAME");
        }
    }
}