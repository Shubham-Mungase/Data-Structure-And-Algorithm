// class Solution {
//     public int[] twoSum(int[] nums, int target) {

//         for(int i=0;i<nums.length;i++)
//         {
//             for(int j=1;j<nums.length;j++)
//             {
//                 if(nums[i]+nums[j]==target)
//                     return new int[]{i,j};
//             }
//         }
//      return new int[]{};
        
//     }
// } first solution with brute force TC:O(n^2) SC:O(1)

//optimal solution
class Solution {
     public int[] twoSum(int[] nums, int target) {
     
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int i=0;i<nums.length;i++)
     {
        int complement=target-nums[i];
        if(map.containsKey(complement))
        {
            return new int[]{map.get(complement),i};
        }
        map.put(nums[i],i);
     }
     return new int[]{};
     
     }
}
