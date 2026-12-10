class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> s=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            s.add(nums[i]);
        }
        int missing=1;
        while(s.contains(missing)){
            missing++;
        }
        return missing;
    }
}