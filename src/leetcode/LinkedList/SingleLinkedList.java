package leetcode.LinkedList;

// head
// data + next -> data + next -> data + null
public class SingleLinkedList {
    public static void main(String[] args) {

        CustomLinkedList list = new CustomLinkedList();
        list.insertFirst(10);
        list.insertFirst(20);
        list.display();
        
    }

}
class Node{
    int data;
    Node next;
    
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
class CustomLinkedList{
    Node head = null;
//    insert 1st
    public void insertFirst(int data){
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
        
    }
//    inser last

    public void insertLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    // head
// data + next -> data + next -> data + null
//    insert at index
    public void insertIndex(int index, int data){
        if(index < 0){
            System.out.println("INVALID INDEX");
            return;
        }
        if(head == null){
            insertFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;


        
    }
    public void deleteFirst(){
        
    }
    public void deleteLast(){
        
    }
    public void deleteIndex(){
        
    }
    public void display(){
        if(head == null){
            System.out.println("IS EMPTY");
            return;
        }
            Node temp = head;
            while(temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
    }
}

