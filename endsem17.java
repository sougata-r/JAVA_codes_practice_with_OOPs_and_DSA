public class endsem17 extends Thread{
    public void run(){
        for (int i=0;i<5;i++){
            try {
                endsem17.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        endsem17 t1=new endsem17();
        endsem17 t2=new endsem17();
        endsem17 t3=new endsem17();
       t1.start();
       try {
           t1.join(600);
       }
       catch (Exception e){
           System.out.println(e);
       }
       t2.start();
       t3.start();

    }
}
