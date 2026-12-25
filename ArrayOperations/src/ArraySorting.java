import java.util.Arrays;

public class ArraySorting {
    public static void main(String[] args) {
        int[] ns={28, 12, 89, 73, 65, 18, 96, 50, 8, 36};
        System.out.println(Arrays.toString(ns));
        //冒泡排序
        /*for(int i=0;i<ns.length;i++){
            for(int j=0;j<ns.length-i;j++){
                if(ns[i]>ns[j]){
                    int temp=ns[i];
                    ns[i]=ns[j];
                    ns[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(ns));*/
        Arrays.sort(ns);
        System.out.println(Arrays.toString(ns));
    }
}
