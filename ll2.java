public class ll2 {
    public static class node{
        public static void display(node head){
           //node temp=head;
            while(head!=null){
                System.out.print(head.data+" ");
                head=head.next;
            }
        }
        public static void displayr(node head) {
            //node temp=head;
                if(head==null)
                    return;
                System.out.print(head.data + " ");
                displayr(head.next);

        }
        public static void revdisplayr(node head) {
            //node temp=head;
            if(head==null)
                return;
            revdisplayr(head.next);
            System.out.print(head.data + " ");
//            revdisplayr(head.next);

        }
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }

    public static void main(String[] args) {

        node x=new node(5);
        node a=new node(7);
        node b=new node(9);
        node c=new node(91);
        node d=new node(20);
        x.next=a;
        a.next=b;
        b.next=c;
        c.next=d;
        node m=new node(100);
        a.next=m;
        m.next=b;
        node.displayr(x);
        System.out.println();
        node.revdisplayr(x);
    }
}