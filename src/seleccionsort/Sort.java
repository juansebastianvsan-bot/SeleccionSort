/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package seleccionsort;

/**
 *
 * @author USUARIOI
 */
public class Sort {
    private int num[];
    private int tamaño;
    

    public Sort(int tamaño) {
        num = new int [tamaño];
        this.tamaño = tamaño;
    }
    
    public void mostrar() {
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + "\n");
        }
    }
    
    public void agregar (int indice, int number){
        
        if(indice<num.length){
            num[indice] = number;
            indice++;
        }
        
    }
    
    public void seleccionSort(){
        
        for (int i = 0; i < num.length-1; i++) {
            int min= i;
            for (int j = i+1; j < num.length; j++) {
                if(num[min]>num[j]){
                    min=j;
                }
            }
            int temp = num[i];
            num[i]=num[min];
            num[min]=temp;
              
        }
        
    }
    
}
