public class CContainsDuplicate {

    public static void main(String[] args) {

        int[] nums = {1,1,1,3,3,4,3,2,4,10};

        int total = 0;

        for(int index = 0; index < nums.length; index++){

            for(int count = index + 1; count < nums.length; count++){

                if(nums[index] == nums[count]){
                    total++;
                }
            }
        }

        if(total > 0){
            System.out.print(true);
        }

        else{
            System.out.print(false);
        }

    }
}