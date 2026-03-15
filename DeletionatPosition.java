import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class LinkedList{
    Node head=null;
    public void insertAtEnd(int value){
        Node newNode=new Node(value);
        if(head==null){
            head=newNode;
        } 
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    public void deleteAtPosition(int pos){
        if(head==null){
            System.out.println("empty");
            return;
        }
        if(pos==1){ 
            head=head.next;
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1 && temp!=null;i++){
            temp=temp.next;
        }
        if(temp==null || temp.next==null){
            System.out.println("Position");
            return;
        }
        temp.next=temp.next.next;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        LinkedList list=new LinkedList();
        System.out.print("number of elements: ");
        int n=sc.nextInt();
        System.out.println("Enter elements:");
        for (int i=0;i<n;i++){
            int val=sc.nextInt();
            list.insertAtEnd(val);
        }
        System.out.println("Original list:");
        list.display();
        System.out.print("Enter position to delete:");
        int pos=sc.nextInt();
        list.deleteAtPosition(pos);
        System.out.println("List after deleting at position "+pos +":");
        list.display();
    }
}
