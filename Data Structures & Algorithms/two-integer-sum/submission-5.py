class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:

        ans=[]
        my_dict ={} 

        for i in range(len(nums)):
            my_dict[nums[i]]=i


        for a_idx in range(len(nums)):
            a=nums[a_idx]
            b=target-a
            b_idx=my_dict.get(b);
            if b in my_dict and b_idx!= a_idx :
                ans.append(a_idx)
                ans.append(b_idx)
                return ans
                
        return []


