public class Solution {
    public static void task01() {
        int[] intArray = {35, 22, 17, 85, 36 };
        int n = intArray.length;
        int max = intArray[0];
        for(int i = 0; i < n; i++) {
            if(intArray[i] > max) {
                max = intArray[i];
            }
        }
        System.out.printf("Max = %d\n", max);
    }
}
