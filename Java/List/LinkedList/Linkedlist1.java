package Java.List.LinkedList;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Linkedlist1 {
    Node head;
    void add(int data){
        Node node=new Node(data);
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
    void remove(int data){
        if(head==null){
            return;
        }
        if(head.data==data){
            head=head.next;
            return;
        }
        Node temp = head;
        Node prev=null;
        while(temp!=null && temp.data!=data ){
            prev=temp;
            temp=temp.next;
        }
        if (temp == null) {
        return;
    }
        prev.next=temp.next;

    }
    void reverse(){
        
    }
    
    public static void main(String[] args){
        Linkedlist1 list = new Linkedlist1();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.display();
        list.remove(30);
        System.out.println();
        list.display();

    }
}
