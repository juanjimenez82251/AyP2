
package poo;

/**
 *
 * @author jimen
 */
public class POO {

    
    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan",16);
        persona1.Saludar();
        
        Persona persona2 = new Persona("Mari");
        persona2.edad = 16;
        persona2.Saludar();
        
        
        Estudiante estudiante1 = new Estudiante("Pedro", 20, 1);
        
        estudiante1.Saludar();

    }
    
}
