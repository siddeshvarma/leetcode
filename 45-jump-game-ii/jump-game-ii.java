class Solution {
    public int jump(int[] nums) {
        int jump=0;
        int l=0;
        int r=0;
        while(r<nums.length-1){
            int temp=0;
            for(int i=l;i<=r;i++){
                temp=Math.max(temp,(i+nums[i]));
            }
            l=r+1;
            r=temp;
            jump++;
        }return jump;
    }
}