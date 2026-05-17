import java.util.*;
public class CountDigits {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int numCount=0;
        for(int i=0;i<s.length();i++){

            if (Character.isDigit( s.charAt(i) )){
                numCount++;
            }
        }
        System.out.println(numCount);

    }
}
