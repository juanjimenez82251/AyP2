package listas;

public class Nodos{
    int dato;
    Nodos enlace;
    
    public Nodos(int dato){
        this.dato = dato;
        enlace = null;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public Nodos getEnlace() {
        return enlace;
    }

    public void setEnlace(Nodos enlace) {
        this.enlace = enlace;
    }
    
    
}