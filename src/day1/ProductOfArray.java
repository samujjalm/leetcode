package day1;

public class ProductOfArray {
    public int[] productExceptSelf(int[] nums) {
        int[] leftProduct = new int[nums.length];
        leftProduct[0] = nums[0];
        int[] rightProduct = new int[nums.length];
        rightProduct[nums.length - 1] = nums[nums.length - 1];
        int[] result = new int[nums.length];
        for (int i = 1; i < nums.length; i++) {
            leftProduct[i] = nums[i] * leftProduct[i - 1];
        }
        for (int i = nums.length - 2; i > 0; i--) {
            rightProduct[i] = nums[i] * rightProduct[i + 1];
        }

        for (int i = 0; i < nums.length; i++) {
            if(i == 0) {
                result[i] = rightProduct[i+1];
            } else if(i == nums.length - 1) {
                result[i] = leftProduct[i-1];
            } else {
                result[i] = leftProduct[i-1] * rightProduct[i+1];
            }
        }
        return result;
    }
}
