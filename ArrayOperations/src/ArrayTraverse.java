import java.util.Arrays;

public class ArrayTraverse {
    public static void main(String[] args) {
        //请按倒序遍历数组并打印每个元素：
        //1.
        int[] ns = { 1, 4, 9, 16, 25 };
        // 倒序打印数组元素:
        for (int n : ns) {
            System.out.println(n);
        }
        //2
        System.out.println(Arrays.toString(ns));
    }
}
