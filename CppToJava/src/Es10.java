public class Es10 
{
    public static void main(String[] args)    
    {
        String st="letteia";
	    String s2="lettera";
        StringBuilder sb = new StringBuilder(st);
        int i;

        if(st.length()>s2.length())
        {
            for(i=0; i<s2.length(); i++)
                if(st.charAt(i)!=s2.charAt(i))
                {
                    sb.deleteCharAt(i);
                    st=sb.toString();
                }
        }
        else if(st.length()<s2.length())
        {
            for(i=0; i<st.length(); i++)
                if(st.charAt(i)!=s2.charAt(i))
                    s2=s2.substring(i);

            st=st.substring(0, i-1);
            st=st.concat(s2);
        }
        else
        {
            for(i=0; i<st.length()-1; i++)
                if(st.charAt(i)==s2.charAt(i+1) && s2.charAt(i)==st.charAt(i+1))
                    st=st.substring(0, i)+s2.substring(i, s2.length());
        }

        System.out.println(st);
    }
}