package Java;

class Node{
    int data;
    Node next;

Node(int data){
    this.data=data;
    this.next=null;
}
}
public class SimpleLinkedList{

    Node head;
    public void append(int data){
        Node newnode= new Node(data);
        if(head==null){
            head=newnode;
            return;
        }

        Node current = head;

        while(current.next!=null){
            current = current.next;
        }

        current.next=newnode;

        

    }
    public void prepend(int data){
        Node newnode = new Node(data);
        newnode.next=head;
        head=newnode;
    }
    public void printlist(){

        Node current=head;

        while(current!=null){
            System.out.print(current.data + "->");
            current=current.next;
        }
        System.out.println("null");

    }

    public void delete(){


        if(head==null) return;
        head=head.next;
        }
    





public static void main(String[] args){

    SimpleLinkedList list = new SimpleLinkedList();

    list.append(10);
    list.append(20);
    list.append(30);
    list.prepend(12);

    list.printlist();

    list.delete();
    
        System.out.println("After deletion:");
        list.printlist();   // Output: 10->20->30->null
}
}