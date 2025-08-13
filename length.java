import linkedlist1.basics1;

public class length {
    public static void length(node head){
        int c=0;
        while (head!=null){
            c++;
            head=head.next;
            //System.out.println(c);
        }
        System.out.println(c);

    }
    public static class node{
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
        length(x);
    }
}
