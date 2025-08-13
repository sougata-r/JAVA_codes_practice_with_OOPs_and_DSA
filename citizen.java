import java.util.Scanner;
class InvalidAgeException extends Exception{
     InvalidAgeException(String s){
        super(s);
    }
}

 class citizen  {
    String name;
    int age;
    int aadhar;
    citizen(){
        Scanner sc=new Scanner(System.in);
        name=sc.nextLine();
        age=sc.nextInt();
        aadhar= sc.nextInt();
    }
    void  eligible() throws InvalidAgeException{
        if(age<18)
            throw new InvalidAgeException("not eligible");
        else
            System.out.println(name+"is eligible ");
    }

     public static void main(String[] args) {
         //citizen obj=new citizen();
         try {
             citizen obj=new citizen();
             obj.eligible();
         }
         catch (InvalidAgeException e){
             System.out.println(e.getMessage());

         }
     }
}

