public class Stack 
{
    private int[] stack;
    private int index=-1;
    private int size;

    public Stack()
    {
    }

    public Stack(int dim)
    {
        size=dim;
        stack=new int[size];
    }
    
    public void setSize(int dim)    //set dimension of the stack
    {
        size=dim;
        stack=new int[size];
    }

    public int top()    //return the top of the stack
    {
        return stack[index];
    }

    public void push(int value) //insert value at the top of the stack
    {
        if(index<size)
        {
            index++;
            stack[index]=value;
        }
        else
        {
            System.out.print("ERROR: stack is too small");
            System.exit(0);
        }
    }

    public void pop()   //remove value from the top
    {
        if(index>=0)
        {
            stack[index]=0;
            index--;
        }
    }

    public boolean empty()    //return true if stack is empty
    {
        return index==-1?true:false;
    }

    public int sizeOf() //return the number of elements
    {
        return index+1;
    }
}