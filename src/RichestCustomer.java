class Solution {
    public static int maximumWealth(int[][] accounts) {

        int len = accounts.length;

        int[] ans = new int[len];

        for(int index = 0; index < len; index++){

            int sum = 0;

            for(int j = 0; j < accounts[index].length; j++){

                sum += accounts[index][j];

            }

            ans[index] = sum;
        }

        int largest = ans[0];

        for(int index = 0; index < ans.length; index++){

            if(ans[index] > largest){

                largest = ans[index];

            }
        }

        return largest;
    }

    public static void main(String[] args){
        int[][] accounts = {{1,5}, {7,3}, {3,5}};

        int result = maximumWealth(accounts);

        System.out.print(result);
    }
}