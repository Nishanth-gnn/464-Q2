class Solution {
    public boolean partitionArray(int[] nums, int k) {
         int n=nums.length;
        if(n%k==0){
         HashMap<Integer,Integer> hm =new HashMap<>();
         for(int i=0;i<n;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
         }
         boolean flag=true;
         for(Integer key: hm.keySet()){
          if(hm.get(key)>(int)(n/k)){
            flag=false;
            break;
          }
         }
         return (flag);
        }
        else
        return (false);
    }
}
