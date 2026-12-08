package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DeleteMiddleNodeOfLInkedList{

    static class ListNode{

        int val;
        ListNode next;

        public ListNode(int val){ this.val = val;}
        public ListNode(int val, ListNode next){this.val = val; this.next = next;}
    }

    public static ListNode deleteMiddleNode(ListNode head){
        //find out how many items in the node 0(n)
        //n % 2, of the items, if remainder middle_item + 1, if no remainder middle_item
        //reference before middle points at something else

        if(head == null){
            return head;
        }

        int items = 0;
        ListNode pointer = head;

        while (pointer != null){
            System.out.println(pointer.val);
            items++;
            pointer = pointer.next;
        }

        System.out.println("Total Number Of Items In LinkedList: " + items);

        boolean perfectMiddle = items % 2 == 0;
        int middlePoint = perfectMiddle ? items + 1 : (int)Math.ceil(items);
        int calculateUpTo = middlePoint - 1;

        while(middlePoint != 0){

            if (middlePoint == 2) {
                pointer.next = pointer;
                break;
            }

            middlePoint--;
        }


        return head;
    }


    public static void main(String[] args) {

        ListNode test = new ListNode(1);
        test.next = new ListNode(3);
        test.next.next = new ListNode(4);
        test.next.next.next = new ListNode(7);
        test.next.next.next.next = new ListNode(1);
        test.next.next.next.next.next = new ListNode(2);
        test.next.next.next.next.next.next = new ListNode(6);


        ListNode testResult = deleteMiddleNode(test);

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