//Create an user defined exception named CheckArgument to check
//the number of arguments passed through command line. If the number of arguments is
//less than four then throw the Check Argument exception, else print the addition of squares
//of all the four elements.
class checkArgument extends Exception{
    checkArgument(String s){
        super(s);
    }
}

public class l6q5 {
    public static void main(String[] args) {
        try {
            if(args.length<4)
                throw new checkArgument("exception found");
            else {
                int sum=0;
                for (int i=0;i<4;i++){
                    int num=Integer.parseInt(args[i]);
                    sum+=num*num;

                }
                System.out.println(sum);
            }
        }
        catch (checkArgument e){
            System.out.println(e.getMessage());

        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
