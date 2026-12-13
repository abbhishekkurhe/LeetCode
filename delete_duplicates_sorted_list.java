import java.util.Scanner;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

class Solution {

    public ListNode deleteDuplicates(ListNode head) {

        ListNode temp = head;

        while (temp != null && temp.next != null) {

            if (temp.val == temp.next.val) {
                temp.next = temp.next.next;
            }
            else {
                temp = temp.next;
            }
        }

        return head;
    }
}

public class delete_duplicates_sorted_list {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ListNode head = null;
        ListNode tail = null;

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {

            int data = sc.nextInt();

            ListNode newNode = new ListNode(data);

            if (head == null) {
                head = newNode;
                tail = newNode;
            }
            else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        Solution obj = new Solution();

        head = obj.deleteDuplicates(head);

        System.out.println("Linked List after removing duplicates:");

        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");

        sc.close();
    }
}