public class Pattern {
    public static void main(String[] args){
        int star=1;
        for(int i=1;i<=10;i++){
            for(int j=1;j<=9;j++){
                if(star>=j || j>9-star) {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
            if (i>=5){
                star-=1;
                continue;
            }
            star+=1;
        }
    }
}
