class Solution {
    public String reverseVowels(String s) {
        int[] vov=new int[200];
        StringBuilder st=new StringBuilder(s);
        vov['a']=vov['e']=vov['i']=vov['o']=vov['u']=vov['A']=vov['E']=vov['I']=vov['O']=vov['U']=1;
        int front=0;
        int back=s.length()-1;
        while(front<back){
            while(front<back && vov[st.charAt(front)]!=1){
                front++;
            }
            while(front<back && vov[st.charAt(back)]!=1){
                back--;
            }
            char temp=st.charAt(front);
            st.setCharAt(front,st.charAt(back));
            st.setCharAt(back,temp);
            front++;
            back--;
        }
        return st.toString();
    }
}