public class insert2 {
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
            int size(){
                node temp=head;
                int c=0;
                while (temp!=null){
                    c++;
                    temp=temp.next;

                }
                System.out.println();
                return c;

            }
            int getat(int indx){
                node temp=head;
                for(int i=0;i<indx;i++)
                    temp=temp.next;
                return temp.data;
            }
            void insertatend2(int data){
               node temp=new node(data);
               node t1=head;
                while (t1.next!=null){
                    t1=t1.next;

                }
                t1.next=temp;

            }
            void del1(){
                head=head.next;
            }
            void dellast(){
                node temp=head;
                while (temp.next!=null ) {
                    temp = temp.next;
                    if(temp.next.next==null)
                        temp.next=null;
                }
            }
            void delete(int pos){
                node temp=head;
                node p=head;
                for (int i=1;i<pos-1;i++){
                    temp=temp.next;

                }
                temp.next=temp.next.next;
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
        ll.del1();
        ll.displayr();
        System.out.println();
        ll.dellast();
        ll.displayr();
        System.out.println();
        ll.delete(1);
        ll.displayr();

    }
}


