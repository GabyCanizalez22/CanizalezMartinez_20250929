/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package canizalezmartinez20250929;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //INSTANCIAMOS LA VARIABLE (REFERENCIA O PUNTERO)
         BusquedaBinaria buscar = new BusquedaBinaria();
         //SE ESTABLECE UN ARREGLO UNIDIMENSIONAL 
         int [] arreglo = {17,19,21,23,25,27,29,31};
         //SE ESTABLECE UN VALOR A BUSCAR
         int a_buscar = 17;
         //SE IMPLEMENTA EL METODO CORRESPONDIENTE A LA BUSQUEDA DE VALORES EN 
         //ARREGLOS UNIDIMENSIONALES Y MEDIANTE LA HERENCIA SE REALIZA LA EJECUCION
         //DEL METODO BUSCARENTEROARRAY(), ENVIANDO LOS PARAMETROS NECESARIOS
         int posicion = buscar.buscarEnteroArray(arreglo, a_buscar);
         //SE EVALUA EL RESULTADO DEVUELTO POR EL METODO
         if(posicion != -1){
             //SI SE ENCONTRO EL ERROR
             System.out.println("El valor "+a_buscar+" esta en la posicion "+posicion);   
         }else{
             System.out.println("no se encontro el valor de "+a_buscar);
         }
         
         int [][] matriz = {
             {  1,  2,  3},
             {  7,  9,  11},
             {  13, 15, 17}
         };
        
             buscar.buscarEnteroMatriz(matriz,a_buscar);
                 
    }
    
}
