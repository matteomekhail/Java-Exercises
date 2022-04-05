import java.util.Scanner;

public class DemoStack 
{
    public static void main(String[] args) 
    {
        int dim, n;
        Scanner input=new Scanner(System.in);

        System.out.print("Dimensione dello stack: ");
        dim=input.nextInt();

        Stack s=new Stack();
        s.setSize(dim);

        System.out.print("Quanti elementi: ");
        n=input.nextInt();

        for(int i=1; i<=n; i++)
            if(s.sizeOf()<dim)
                s.push(10*i);

        System.out.println(s.sizeOf());
        
        while(!s.empty())
        {
            System.out.print(s.top() + " ");
            s.pop();
        }

        input.close();
    }
}
