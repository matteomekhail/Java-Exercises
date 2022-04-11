import java.util.LinkedList;
import java.util.Queue;

public class Tree 
{
    private class Nodo
    {
        private int info;
        private Nodo dx;
        private Nodo sx;

        public Nodo(int info, Nodo sx, Nodo dx)
        {
            this.info=info;
            this.sx=sx;
            this.dx=dx;
        }
    }

    private Nodo root;
    
    public Tree()
    {
        root=null;
    }

    public void aggiungi(int info)
    {
        root=inserisci(root, info);
    }

    private Nodo inserisci(Nodo root, int info)
    {
        if(root==null)
            root=new Nodo(info, null, null);  
        else
        {
            if(info<=root.info)
                root.sx=inserisci(root.sx, info);
            else
                root.dx=inserisci(root.dx, info);
        }
        
        return root;
    }

    public void inorder()
    {
        inorder(root);
    }

    private void inorder(Nodo root)
    {
        if(root!=null)
        {
            inorder(root.sx);
            System.out.println(root.info + " ");
            inorder(root.dx);
        }
    }

    public void preorder()
    {
        preorder(root);
    }

    private void preorder(Nodo root)
    {
        if(root!=null)
        {
            System.out.println(root.info + " ");
            preorder(root.sx);
            preorder(root.dx);
        }
    }

    public void postorder()
    {
        postorder(root);
    }

    private void postorder(Nodo root)
    {
        if(root!=null)
        {
            postorder(root.sx);
            postorder(root.dx);
            System.out.println(root.info + " ");
        }
    }

    public void bfs()
    {
        bfs(root);
    }

    private void bfs(Nodo Root)
    {
        Queue<Nodo> Q=new LinkedList<Nodo>();
        Q.add(root);

        while(!Q.isEmpty())
        {
            if(Q.element().sx!=null)
                Q.add(Q.element().sx);
            if(Q.element().dx!=null)
                Q.add(Q.element().dx);
            
            System.out.println(Q.element().info + " ");

            Q.remove();
        }
    }
}