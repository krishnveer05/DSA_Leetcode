class Solution:
    def isPalindrome(self, x: int) -> bool:

        if x<0:
            return False

        act,rev=x,0
        while not x==0:
            dig=x%10
            rev=rev*10+dig
            x//=10
        
        if act==rev:
            return True
        
        return False

        