public class Max {
    public static void main(String[] args){

        int[] arr={13,543,13,214,322,1};
        int max=arr[0];
        int smax=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(max<arr[i]){
                smax=max;
                max=arr[i];
            } else if (smax<arr[i] && arr[i]<max) {
                smax=arr[i];
            }
        }
        System.out.println("Maximum:"+max);
        System.out.println("Secound Maximum:"+smax);
    }
}
