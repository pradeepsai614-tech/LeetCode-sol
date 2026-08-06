class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left=0;
        int right=numbers.length-1;
        int sumvalue=0;
        while(right>left){
             sumvalue=numbers[left]+numbers[right];
            if(sumvalue==target){
                return new int[]{left+1,right+1};
            }
            else if(sumvalue>target){
                right--;
            }
            else{
                left++;
            }
        }
        return new int[]{-1,-1};   
    }
}