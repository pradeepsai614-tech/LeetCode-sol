class Solution:
    def isPalindrome(self, s: str) -> bool:
        s_ans="".join(ch.lower() for ch in s if ch.isalnum()) 
        j=len(s_ans)-1
        i=0
        while(j>i):
            if s_ans[i] !=s_ans[j]:
                return False
            j-=1
            i+=1
        return True