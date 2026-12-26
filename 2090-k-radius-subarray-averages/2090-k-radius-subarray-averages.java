class Solution {
    public int[] getAverages(int[] nums, int k) {
        int[] result=new int[nums.length];
        Arrays.fill(result, -1);
        int window=2*k+1;
        long sum=0;
        if(window > nums.length){
            return result;
        }
        for(int i=0;i<window;i++){
            sum+=nums[i];
        }
        result[k]=(int)(sum/window);
        for(int j=window;j<nums.length;j++){
            sum=sum-nums[j-window]+nums[j];
            result[j-k] = (int)(sum / window);
        }
        return result;
    }
}