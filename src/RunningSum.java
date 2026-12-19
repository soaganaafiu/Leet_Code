class Solution {
    public int[] RunningSum(int[] nums) {
        int len = nums.length;

        int previous = 0;

        int[] answer = new int[len];

        for(int index = 0; index < len; index++){

            answer[index] = nums[index] + previous;

            previous = answer[index];
        }

        return answer;
    }
}