
public class TwoSUM {
    public int[] twoSum(int[] nums, int target) {
        for (int i =0 ; i < nums.length ; i++){
            for(int j = i + 1 ; j < nums.length  ; j++){
                int  result = (nums[i] + nums[j]);
                if(result == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[] {};
    }
    public static void main(String args[]){
        TwoSUM sol = new TwoSUM();
        int[] nums = {1,5,4,2};
        int target = 7;
         int[] solution =  sol.twoSum(nums,target);
        System.out.println(solution[0] + ", " + solution[1]);
    }
}
