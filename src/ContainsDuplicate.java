import java.util.HashSet;

class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> ans = new HashSet<>();

        for(int index = 0; index < nums.length; index++){
            if(ans.contains(nums[index])){
                return true;
            }

            else{
                ans.add(nums[index]);
            }

        }

        return false;
    }
}