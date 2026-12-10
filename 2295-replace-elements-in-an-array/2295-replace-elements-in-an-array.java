class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int pos=operations[i][0];
            int num=operations[i][1];
            int idx=map.get(pos);
            nums[idx]=num;
            map.remove(pos);
            map.put(num,idx);
        }
        return nums;
    }
}