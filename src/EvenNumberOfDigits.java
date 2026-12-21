class EvenNumberOfDigits {
    public int findNumbers(int[] nums) {

        int ans = 0;

        for(int index = 0; index < nums.length; index++){

            int count = 0;

            int number = nums[index];

            while(number != 0){

                number /= 10;

                count++;
            }

            if(count % 2 == 0){
                ans++;
            }
        }

        return ans;
    }
}