public class Thr extends Thread 
{
    private char letter;

    public void setLetter(char newLetter)
    {
        letter=newLetter;
    }

    public Thr()
    {}

    public Thr(char newLetter)
    {
        letter=newLetter;
    }

	public void run() 
    {
		for(;;) 
            System.out.println(letter);
	}
}