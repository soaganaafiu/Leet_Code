import java.util.Arrays;

public class RunningSum {
    public static int[] runningSum(int[] nums) {
        int len = nums.length;

        int previous = 0;

        int[] answer = new int[len];

        for(int index = 0; index < len; index++){

            answer[index] = nums[index] + previous;

            previous = answer[index];
        }

        return answer;
    }

    public static void main(String[] args){
        int [] nums = {3, 4, 7, 4, 3};

        int[] result = runningSum(nums);

        System.out.print(Arrays.toString(result));
    }
}