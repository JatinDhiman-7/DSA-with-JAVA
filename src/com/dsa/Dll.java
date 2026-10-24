package com.dsa;

public class Dll {
       private Node head;

        public  void inserFirst(int val){
            Node node=new Node(val);
            node.next=head;
            node.prev=null;
            if(head!=null){
                head.prev=node;
            }
            head=node;
        }

        public void display(){
            Node temp=head;
            Node last=null;
            while(temp !=null){
                System.out.print(temp.val + " - >");
                last=temp;
                temp=temp.next;

            }
            System.out.println("END");
            System.out.println("Print itn reverse");
            while(last!=null){
                System.out.print(last.val+ " - >");
                last=last.prev;
            }
            System.out.println("START");


        }


        public void insertLast(int val){
            Node node=new Node(val);
            Node last=head;
            node.next=null;
            if(head==null){
                node.prev=null;
                head=node;
                return;
            }

            while(last.next!=null){
                last=last.next;
            }
            last.next=node;
            node.prev=last;
        }




    private static class Node{
         int val;
         Node next;
         Node prev;

        public Node(int val){
        this.val=val;
        }

        public Node(int val,Node next,Node prev){
            this.val=val;
            this.next=next;
            this.prev=prev;
        }
    }
}
