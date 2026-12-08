import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class bt_in_traversal {

    static void inorder(TreeNode root, ArrayList<Integer> result) {
        if (root == null) {
            return;
        }

        inorder(root.left, result);
        result.add(root.val);
        inorder(root.right, result);
    }

    static TreeNode createTree(Scanner sc) {
        System.out.print("Enter node value (-1 for no node): ");
        int val = sc.nextInt();

        if (val == -1) {
            return null;
        }

        TreeNode root = new TreeNode(val);

        System.out.println("Enter left child of " + val);
        root.left = createTree(sc);

        System.out.println("Enter right child of " + val);
        root.right = createTree(sc);

        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create Binary Tree:");
        TreeNode root = createTree(sc);

        ArrayList<Integer> result = new ArrayList<>();

        inorder(root, result);

        System.out.println("Inorder Traversal: " + result);

        sc.close();
    }
}