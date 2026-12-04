class Solution {
    public int countPairs(List<Integer> nums, int target) {

        Collections.sort(nums);

        int i = 0, j = nums.size()-1;

       int count = 0;

        while(i < j){
            int sum = nums.get(i)+ nums.get(j);

            if (sum < target){
                count = count+ (j-i);
                i += 1;
            }
            else{
                j-= 1 ;

            }




        }

        return count;
        
    }
}