import java.util.*;
public class Main {
    Node head;
    class Node{
        String data;
        Node next;

        Node(String data){
            this.next = null;
            this.data = data;
        }
    }

    // add node at the end
    public void atLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }

    // reverse List
    public void reverseList(){
        Node prev = null;
        Node current = head;
        Node next;

        while(current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // print List
    public void printList(){
        Node current = head;
        while(current != null){
            System.out.print(current.data+"-->");
            current = current.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args){
        Main list = new Main();
        list.atLast("a");
        list.atLast("b");
        list.atLast("c");
        list.atLast("d");

        list.printList();
        list.reverseList();
        list.printList();

    }
}

