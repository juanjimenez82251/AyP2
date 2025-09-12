
package listas;

public class ListaSimplementeLigada {
    private Nodos punta;
    
    public ListaSimplementeLigada(){
        punta = null;
    }

    public Nodos getPunta() {
        return punta;
    }

    public void setPunta(Nodos punta) {
        this.punta = punta;
    }
    
    public void InsertarInicio(int dato){
        var x = new Nodos(dato);
        
        if(punta != null)
        {
            x.setEnlace(punta);
        }
        punta = x;
    }
    
    public void MostrarDatos()
    {
        Nodos p = punta;
        if(punta == null)
        {
        System.out.println("La lista está vacía");
        }
        else
        {
            while(p != null)
            {
                System.out.println(p.getDato());
                p = p.getEnlace();
            }
        }
    
    }
    
    public void InsertarFinal(int dato)
    {
    Nodos x = new Nodos(dato);
    Nodos p = punta;
    if(punta == null)
    {
       punta = x;
    }
    else
    {
         while(p.getEnlace()!=null)
         {
         p = p.getEnlace();
         }
         p.setEnlace(x);
    }
 
    }
 }
    
    
