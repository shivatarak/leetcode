class Solution(object):
    def shuffle(self, nums, n):
        """
        :type nums: List[int]
        :type n: int
        :rtype: List[int]
        """
        ans=[]
        i=0
        k=len(nums)
        while n<k:
            ans.append(nums[i])
            ans.append(nums[n])
            i=i+1
            n=n+1
        return ans

