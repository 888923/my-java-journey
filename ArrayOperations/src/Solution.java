import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hash=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            if(hash.containsKey(target-nums[i])){
                return new int[]{hash.get(target-nums[i]),i};
            }
            hash.put(nums[i],i);
        }
        return new int[0];
        //int n = 123;
        //
        //// 1. 最常用：String.valueOf()
        //String s1 = String.valueOf(n);
        //
        //// 2. Integer.toString()
        //String s2 = Integer.toString(n);
        //
        //// 3. 字符串拼接（会调用转换，但可读性一般）
        //String s3 = "" + n;
        //
        //// 4. String.format()
        //String s4 = String.format("%d", n);
        //
        //// 5. new Integer(n).toString() / Integer.valueOf(n).toString()（不推荐，创建对象）
        //String s5 = Integer.valueOf(n).toString();
        //C / C++ / Python / Go：string 或类似类型可以直接下标，比如 Python 的 s[i]、C++ 的 s[i]。
        //
        //Java 里先转数组：
        //
        //java
        //char[] arr = s.toCharArray();
        //if (arr[i] != arr[arr.length - i - 1]) { ... }
        //转完以后就能用 [] 了。或者题目传入的本来就是 char[] s。
        //
        //Java 里字符串的正确取字符方式
        //java
        //String s = "aba";
        //char c = s.charAt(i);
        //int len = s.length();  // 注意有括号

    }
}