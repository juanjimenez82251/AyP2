
package poo;

/**
 *
 * @author jimen
 */
public class Persona {
    private String nombre;
    int edad;
    
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
        
    }
    public void setNombres(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombres()
    {    
        return nombre;
    }
    
    public int getEdad(){
        return edad; 
    }
    
    public void Saludar(){
        System.out.println("Hola mi nombre es: " + nombre);
        System.out.println("y mi edad es: " + edad);
    }

    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
}
