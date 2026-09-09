package leetCode;

import java.util.LinkedList;

public class MiddleOfLinkedList {

    private static class ListNode {
        int val;
        ListNode next;
        ListNode(){}

        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    

    public static void main(String[] args) {

        String title = "Sherlock Holmes";
        String formatedTitle = title.replaceAll(" ", "+");

        System.out.println(formatedTitle);
    }
}
