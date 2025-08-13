//class delete1 {
//    public static class node {
//        int data;
//        node next;
//
//        node(int data) {
//            this.data = data;
//        }
//    }
//
//    public static class del {
//        node head = null;
//        node tail=null;
//
//        void insertanypos(int pos, int data) {
//            node t = new node(data);
//            node temp = head;
//            if (head == null)
//                head = temp;
//            for (int i = 1; i < pos - 1; i++) {
//                temp = temp.next;
//            }
//            t.next = temp.next;
//            temp.next = t;
//        }
//
//        void displayr() {
//            node temp = head;
//            while (temp != null) {
//                System.out.print(temp.data + " ");
//                temp = temp.next;
//            }
//        }
//
////        void deletefirst() {
////            head = head.next;
////        }
//    }
//        public static void main(String[] args) {
//            del ll=new del();
//            ll.insertanypos(1,4);
//            ll.insertanypos(2,10);
//            ll.insertanypos(3,30);
//            ll.insertanypos(4,20);
//            ll.displayr();
//    }
//}