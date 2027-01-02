class Solution:
    def secondHighest(self, s: str) -> int:
        a,b=-1,-1
        for i in range(0,len(s)):
            if not s[i].isdigit():
                continue

            ch=int(s[i])
            if ch>a:
                b=a
                a=ch
            elif ch<a and ch>b:
                b=ch
        
        return b
        