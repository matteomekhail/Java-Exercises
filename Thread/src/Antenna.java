public class Antenna 
{
    private float latitudine;
    private float longitudine;
    private String tipo;

    public Antenna(float latitudine, float longitudine, String tipo)
    {
        this.latitudine=latitudine;
        this.longitudine=longitudine;
        this.tipo=tipo;
    }

    public Antenna(Antenna a)
    {
        this.latitudine=a.latitudine;
        this.longitudine=a.longitudine;
        this.tipo=a.tipo;
    }

    public float getLatitudine()
    {
        return latitudine;
    }

    public float getLongitudune()
    {
        return longitudine;
    }

    public String getTipo()
    {
        return tipo;
    }

    public void setLatitudine(float latitudine)
    {
        this.latitudine=latitudine;
    }

    public void setLongitudine(float longitudine)
    {
        this.longitudine=longitudine;
    }

    public void setTipo(String tipo)
    {
        this.tipo=tipo;
    }
}
