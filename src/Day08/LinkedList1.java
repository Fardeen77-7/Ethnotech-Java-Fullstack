package Day08;

public class LinkedList1 {
    private Node head;
    private Node tail;
    private int size;

    void addFirst(int value)
    {
        Node newnode=new Node(value);
        newnode.next=head;
        head=newnode;

        if(tail==null)
        {
            tail=head;
        }
        size++;
    }
    void insert(int index,int value)
    {
        if(index==0)
        {
            addFirst(value);
            return;
        }
        if(index==size)
        {
            addLast(value);
            return;
        }
        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        Node newnode=new Node(value,temp.next);
        temp.next=newnode;
        size++;
    }
    int deleteFirst()
    {
        if(size==0)
        {
            return -1;
        }
        int value=head.value;
        head=head.next;
        size--;
        return  value;
    }
    void addLast(int value) {
        if (tail == null)
        {
            addFirst(value);
            return;
    }
        Node newnode=new Node(value);
        tail.next=newnode;
        tail=newnode;
        size++;
    }
    Node get(int index)
    {
        Node temp=head;
        for(int i=0;i<index;i++)
        {
            temp=temp.next;
        }
        return temp;
    }
    int deleteLast()
    {
        if(size<=1)
        {
            return deleteFirst();
        }
        int value=tail.value;
        Node secondLast=get(size-2);
        tail=secondLast;
        tail.next=null;
        size--;
        return value;
    }
    int delete(int index)
    {
        if(index==0)
        {
           return deleteFirst();
        }
        if(index==size-1)
        {
            return deleteLast();
        }
        Node prev=get(index-1);
        int value=prev.next.value;
        prev.next=prev.next.next;
        size--;
        return value;
    }
      void display()
      {
          Node temp=head;
          while(temp!=null)
          {
              System.out.print(temp.value + "->");
              temp=temp.next;
          }
          System.out.println("End");
      }
    private class Node{
        private int value;
        private Node next;

        public Node(int value)
        {
            this.value=value;
        }
        public Node(int value,Node next)
        {
            this.value=value;
            this.next=next;
        }
    }
    public static void main(String[] args)
    {
        LinkedList1 ll=new LinkedList1();
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addFirst(50);
        ll.display();
        ll.addLast(60);
        ll.display();
        ll.insert(2,8);
        ll.display();
        ll.deleteFirst();
        ll.display();
        ll.deleteLast();
        ll.display();
        ll.delete(2);
        ll.display();
    }
}
