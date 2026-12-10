class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[]op: operations){
            int ov=op[0];
            int nv=op[1];
            int idx=map.get(ov);
            nums[idx]=nv;
            map.remove(ov);
            map.put(nv,idx);
        }
        return nums;
        
    }
}