class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> mp=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            mp.add(nums[i]);
        }
        int cnt=0;
        for(int tmp:mp){
            int current = tmp;
            int temp=0;
            if(!mp.contains(current-1)){
                while(mp.contains(current)){
                    temp++;
                    current++;;
                }
            }
            cnt=Math.max(cnt,temp);
        }return cnt;
    }
}