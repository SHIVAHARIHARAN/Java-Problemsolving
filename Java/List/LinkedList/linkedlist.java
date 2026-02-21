package Java.List.LinkedList;

 class Node{
        int data;
        Node next;
    Node(int data){
        this.data = data;
        this.next=null;
    }
}
public class linkedlist {
    Node head;
    void add(int data){
        Node node = new Node(data);
        if(head==null){
            head=node;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=node;
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        linkedlist list = new linkedlist();
        list.add(10);
        list.add(20);
        list.add(30);      
        list.display();
    }
}



   


