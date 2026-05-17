public class DoubleArr {
    public static void main(String[] args){
        int[] arr={1,2,1};
        int l=arr.length;

        int[] arr2=new int[l*2];

        System.arraycopy(arr, 0, arr2, 0, l);
        System.arraycopy(arr, 0, arr2, l, l);

        for (int j : arr2) {
            System.out.print(j + " ");
        }

    }
}
