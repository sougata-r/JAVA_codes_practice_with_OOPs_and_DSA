class Account{
    int acc_no;
    double balance;
    void input(int a, double b){
        acc_no=a;
        balance=b;
    }
    void display(){
        System.out.println("Account num: "+acc_no+" Balance: "+balance);
    }
}
class Person extends Account{
    String name;

}



class q4 {
    public static void main(String[] args) {

    }
}
