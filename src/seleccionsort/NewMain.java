/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seleccionsort;

/**
 *
 * @author USUARIOI
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       Sort arregloOrdenar = new Sort(5);
               
       arregloOrdenar.agregar(0, 50);
       arregloOrdenar.agregar(1, 30);
       arregloOrdenar.agregar(2, 10);
       arregloOrdenar.agregar(3, 40);
       arregloOrdenar.agregar(4, 20);
       
        System.out.println("Arreglo desordenado : " );
        arregloOrdenar.mostrar();
       
        System.out.println("Arreglo ordenado : ");
        arregloOrdenar.seleccionSort();
        arregloOrdenar.mostrar();
       
    }
    
}
