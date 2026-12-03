class Solution(object):
    def sortedSquares(self, nums):
        
        l1=list()
        #n=len(nums)
        for i in nums:
            l1.append(i*i)
        l1.sort()
        return l1
        