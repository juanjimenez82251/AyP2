
package listas;

import java.util.Scanner;

/**
 *
 * @author jimen
 */
public class Listas {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int opc;
        
        System.out.println("Menú Listas");
        System.out.println("1. Listas Simplemente Ligadas");
        System.out.println("2. Listas Simplemente Ligada Circular");
        System.out.println("3. Listas Doblememte Ligada");
        System.out.println("4. Listas Doblemente Ligada Circular");
        System.out.println("Escriba la opción");
        
        
        opc = sc.nextInt();
        do
        {
             switch(opc)
        {
            case 1: 
                System.out.println("Opcion 1");
                ListaSimplementeLigada lista1 = new ListaSimplementeLigada();
                lista1.InsertarInicio(5);
                lista1.MostrarDatos();
                break;
            case 2:
                System.out.println("Opcion 2");
                break;
            case 3:
                System.out.println("Opcion 3");
                break;
            case 4:
                System.out.println("Opcion 4");
                break;
            case 5:
                System.out.println("Saliendo");
                break;
              
            default:
                System.out.println("Error intente nuevamente");
                  
            
        }
        }
        while(opc != 5);
    }
}
