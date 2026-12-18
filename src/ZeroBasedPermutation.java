import java.util.ArrayList;
import java.util.Arrays;

public class ZeroBasedPermutation {
    public static int[] buildArray(int[] nums){

        int len = nums.length;

        int[] ans = new int[len];

        for(int index = 0; index < len; index++){

            ans[index] = nums[nums[index]];

        }

        return ans;
    }


    public static void main(String[] args){
        int[] nums = {0, 2, 1, 5, 3, 4};

        int[] result = buildArray(nums);

        System.out.print(Arrays.toString(result));
    }
}

