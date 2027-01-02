class Solution:
    def intersection(self, nums1: list[int], nums2: list[int]) -> list[int]:

        st=set(nums2)
        n=len(nums1)

        ans=[]

        for i in range(0,n):
            if nums1[i] in st:
                ans.append(nums1[i])
                st.remove(nums1[i])
        
        return ans




        