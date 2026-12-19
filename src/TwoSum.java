import java.util.HashMap;

class TwoSum {
    public static int[] twoSum(int[] nums, int target) {

        int[] answer = new int[2];

        for(int index = 0; index < nums.length; index++){

            for(int count  = index + 1; count < nums.length; count++){

                if((nums[index] + nums[count]) == target){
                    answer[0] = index;
                    answer[1] = count;
                }
            }
        }

        return answer;
    }


    public static void main(String[] args){

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        for(int index = 0; index < result.length; index++){
            System.out.print(result[index]);
        }

    }
}