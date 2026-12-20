class Solution:
    def maxSubarraySumCircular(self, nums: list[int]) -> int:
        n=len(nums)
        cmax=nums[0]
        maxs=nums[0]
        cmin=nums[0]
        mins=nums[0]
        total=nums[0]
        for i in range(1,n):
            total+=nums[i]
            cmax=max(nums[i],nums[i]+cmax)
            maxs=max(maxs,cmax)

            cmin=min(nums[i],nums[i]+cmin)
            mins=min(mins,cmin)
        if maxs<0:
            return maxs
        return max(maxs,total-mins)