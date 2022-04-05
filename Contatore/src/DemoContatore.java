public class DemoContatore 
{
    public static void main(String[] args)
    {
        Contatore cont=new Contatore();

        for(int i=0; i<10; i++)
            cont.addCont();

        System.out.print(cont.getCont());

        cont.setContToZero();
        cont.subCont();
    }
}