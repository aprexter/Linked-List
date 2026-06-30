package LinkedLIst;

public class Linked {
    static void printLinkedList(Node head){
        Node tamp=head;
        while(tamp!=null){
            System.out.println(tamp.a);
            tamp=tamp.next;
        }
    }
    static int length(Node head){
        Node temp=head;
        int length=0;
        while(temp!=null){
            length++;
            temp=temp.next;
        }
        return length;
    }
    static Node insertAtHead(Node head, int a){
        Node newHead=new Node(a);
        newHead.next=head;
        return newHead;
    }
    static void insertAtMiddle(Node head,int a,int ith){
        if(ith==0){
            insertAtHead(head,a);
        }
        if(ith>length(head)){
            System.out.println("Invalid Position");
        }
        int k=ith;
        Node temp=head;
        while(k!=1){
            temp=temp.next;
            k--;
        }
        Node now=new Node(a);
        now.next=temp.next;
        temp.next=now;


    }

    public static void main(String[] args) {
         Node head=new Node(1);
         Node tail=head;
         tail.next=new Node(2);
         tail=tail.next;
         tail.next=new Node(3);
         tail=tail.next;
         for (int i=4;i<=10;i++){
             tail.next=new Node(i);
             tail=tail.next;
         }
         printLinkedList(head);

    }
}
