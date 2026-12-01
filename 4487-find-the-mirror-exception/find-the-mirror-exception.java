class Solution {
    int rev(int n){
        int r=0;
        while(n>0){
            int a=n%10;
            r=r*10+a;
            n=n/10;
        }
        return r;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int ans=-1;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(!set.contains(rev(nums[i]))){
                ans=nums[i];
            }
        }
        return ans;
    }
}