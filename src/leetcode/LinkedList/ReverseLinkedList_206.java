package leetcode.LinkedList;

public class ReverseLinkedList_206 {

    public static Node_ reverse(Node_ head){
        Node_ prev = null;
        Node_ next = null;
        Node_ current = head;
        while(current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
    public static void display(Node_ head){
        if(head == null){
            System.out.println("EMPTY");
            return;
        }
        Node_ temp = head;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        Node_ head = new Node_(1);
        head.next = new Node_(2);
        head.next.next = new Node_(3);
        System.out.println("ORIGINAL:");
        display(head);
        System.out.println("REVERSE:");
        head = reverse(head);
        display(head);
    }
}
class Node_{
    int data;
    Node_ next;
    Node_(int data){
        this.data = data;
        this.next = null;
    }
}
