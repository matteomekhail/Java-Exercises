public class Es16 
{
    public static void main(String[] args)
    {
        String s="anna";
        System.out.print(isPalindroma(s, 0, s.length()-1));
    }

    public static boolean isPalindroma(String s, int sx, int dx)
    {
        if(dx<=sx)
            return true;
        else if(s.charAt(sx)==s.charAt(dx))
            return isPalindroma(s, sx+1, dx-1);
        else
            return false;
    }
}