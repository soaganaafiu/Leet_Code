import java.util.HashMap;

class RefactoredTwoSum {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> answer = new HashMap<>();

        int[] back = new int[2];

        for (int index = 0; index < nums.length; index++) {

            int difference = target - nums[index];

            if (answer.containsKey(difference)) {
                back[0] = answer.get(difference);
                back[1] = index;
            }

            answer.put(nums[index], index);
        }

        return back;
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