class Solution {
    public void reversestghlp(char[] s,int strt,int ed){
        if(strt>=ed){
            return;
        }
        char temp = s[strt];
        s[strt]=s[ed];
        s[ed]=temp;

    reversestghlp(s,strt+1,ed-1);
    }

    public void reverseString(char[] s) {
        reversestghlp(s,0,s.length-1);
             
    }
}