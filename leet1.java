public class leet1 {
    public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }

    }
    public static class add {
        node head = null;
        node tail = null;

        void insertatend(int data) {
            node temp = new node(data);
            if (head == null) {
                head = temp;

            }
            else
            {
                tail.next = temp;
            }
            tail = temp;
        }
        void insertfirst(int data)
        {
            node temp=new node(data);
            if(head==null)
                head=temp;
            else
            {
                temp.next=head;
                head=temp;
            }

        }
        void insertanypos(int pos,int data)
        {
            node t=new node(data);
            node temp=head;
            if (head==null)
                head=temp;
            for (int i=1;i<pos-1;i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }

        void displayr() {
            node temp=head;
            while(temp!= null) {
                System.out.print(temp.data + " ");
                temp=temp.next;
            }
        }
        int nth(){
            node temp=head;
            node p=head;
            while(temp!=null)
                temp=temp.next;
            if (temp.next==null)
                p= temp;

        return p.data;
        }

    }


    public static void main(String[] args) {
        add ll=new add();
        ll.insertatend(4);
        ll.insertatend(10);
        ll.insertatend(30);
        ll.insertatend(20);
        ll.insertfirst(80);
        ll.insertanypos(2,300);
        ll.displayr();
//        System.out.println(ll.size());
//        System.out.println(ll.getat(3));
//        ll.insertatend2(21);
//        ll.displayr();
        System.out.println();
        System.out.println(ll.nth());

    }
}


