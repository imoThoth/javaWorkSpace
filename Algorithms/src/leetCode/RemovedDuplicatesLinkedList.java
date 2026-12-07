package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class RemovedDuplicatesLinkedList {

    static class ListNode{
        int val;
        ListNode next;

        ListNode(){}
        ListNode(int val){this.val = val;}
        ListNode(int val, ListNode next){this.val = val; this.next = next;}

    }


    public static ListNode deleteDuplicatesPart2(ListNode head){
        //using counters
        //one counter in front of the other
        //compare both counters, and if they are equal
        //fastcounter now equals the value in front
        //both counters then moveforward

        ListNode pointer = head;

        if(head.next == null){
            return new ListNode();
        }

        while (pointer.next != null){
            if(pointer.val == pointer.next.val){
                pointer.next = pointer.next.next;
            }else{
                pointer = pointer.next;
            }
        }

        return head;
    }

    public static ListNode deleteDuplicates(ListNode head){

        ListNode pointer = head;

        while(pointer.next != null){
            if(pointer.val == pointer.next.val) {
                pointer.next = pointer.next.next;
                System.out.println(pointer.val);
            }else{
                pointer = pointer.next;
            }
        }

        return head;
    }

    public static ListNode removeNode(ListNode node){
        ListNode currentNode = node.next;
        ListNode nextNode = node.next.next;
        return new ListNode(1);
    }


    public static void main(String[] args) {
//        ListNode test = new ListNode(1);
//        test.next = new ListNode(1);
//        test.next.next = new ListNode(2);
//        test.next.next.next = new ListNode(3);
//        test.next.next.next.next = new ListNode(3);
//        test.next.next.next.next.next = new ListNode(2);

        ListNode testResult = deleteDuplicatesPart2(new ListNode());

        int[] testResultsArray = toArray(testResult);
        System.out.println(Arrays.toString(testResultsArray));
    }

    public static int[] toArray(ListNode head){
        List<Integer> list = new ArrayList<>();
        ListNode currentHead = head;

        while(currentHead != null){
            list.add(currentHead.val);
            currentHead = currentHead.next;
        }

        return list.stream().mapToInt(i -> i).toArray();
    }
}
