import java.util.Arrays;

public class Ship 
{
    private int x;
    private int y;
    private int dim;
    private boolean direction;
    private int health;
    private boolean[] pos;
    
    public int getX() 
    {
        return x;
    }

    public void setX(int x) 
    {
        this.x=x;
    }

    public int getY() 
    {
        return y;
    }

    public void setY(int y) 
    {
        this.y=y;
    }

    public int getDim() 
    {
        return dim;
    }

    public void setDim(int dim) 
    {
        this.dim=dim;
    }

    public boolean isDirection() //true=verticale, false=orizzontale
    {
        return direction;
    }

    public void setDirection(boolean direction) 
    {
        this.direction=direction;
    }

	public boolean getDirection()
	{
		return this.direction;
	}

    public int getHealth() 
    {
        return health;
    }

    public void setHealth(int health) 
    {
        this.health=health;
    }

    public Ship(int x, int y, int dim, boolean direction) 
    {
        this.x=x;
        this.y=y;
        this.dim=dim;
        this.direction=direction;
        this.health=dim;   
        this.pos=new boolean[dim];

		Arrays.fill(this.pos, true);		
    }

    public boolean checkHit(int x, int y)
    {
        if(this.direction)
		{
            if(y>=this.y && y<this.y+this.dim && x==this.x)
                return true;
		}
		else
		{
			if(x>=this.x && x<this.x+this.dim && y==this.y)
				return true;
		}

        return false;
    }

    public void setHit(int x, int y)
    {
		int pos;

		if(this.direction)
			pos=y-this.y;
		else
			pos=x-this.x;

		this.pos[pos]=false;
        this.health--;
    }

    public boolean isDestroyed()
    {
        System.out.println(this.health);
        return this.health==0?true:false;
    }

	public boolean[] getPos() {
		return pos;
	}
}