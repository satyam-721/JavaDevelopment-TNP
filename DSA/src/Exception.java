import java.util.*;

public class Exception  {
    void Exception(){

    }
    public static void main(String[] args){

        try{
            int input= new Scanner(System.in).nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input Type");
        }
        finally {
            System.out.println("Code ended");
        }
    }
}
