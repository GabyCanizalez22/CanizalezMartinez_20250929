/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canizalezmartinez20250929;

/**
 *
 * @author UFG
 */
//ESTA CLASE SE CONVERTIRA EN UN OBJETO DE MEMORIA RAM EN LA COMPUTADORA
public class BusquedaBinaria {
    
    
    //METODO PARA REALIZAR UNA BUSQUEDA BINARIA DE UN ARREGLO ANIDIMENSIONAL
    public int buscarEnteroArray(int []arreglo, int valorBuscado){
        
         //SE DECLARAN LAS VARIABLES DE INICIO Y FIN
        int inicio = 0;
        int fin = arreglo.length;
        
          //SE REALIZA LA EJECUCION DE BUSQUEDA MIENTRAS QUE EL ARREGLO TENGA AL MENOS
            //UN ELEMENTO
        while(inicio <= fin){
            //SE OBTIENE LA POSICION DEL CENTRO DEL ARREGLO
            int medio = (inicio + fin)/2;
          //SE EVALUA SI EL ELEMENTO EN LA POSICION MEDIA ES IGUAL AL VALOR BUSCADO
            if(arreglo[medio]== valorBuscado){
                return medio;
            }else if(arreglo[medio]< valorBuscado){
                //SE EVALUA SI EL ELEMENTO EN LA POSICION MEDIA ES MENOR QUE EL VALOR BUSCADO
               inicio = medio + 1;
            }else{
                //SE DEDUCE QUE EL ELEMENTO ES MAYOR , POR LO TANTO , EL FIN CAMBIA
                fin = medio - 1;
            }
        }
        
        //SE DEVUELVE -1 CUANDO NO HAY VALORES ENCONTRADOS
        return -1;
    }
    //METODO PARA BUSCAR UN VALOR EN UNA MATRIZ
    public void buscarEnteroMatriz(int [][] matriz, int objetivo){
        //SE DECLARAN LAS FILAS Y LAS COLUMNAS PARA CONOCER LA DIMENSION DE LA MATRIZ
        int filas = matriz.length;
        int columnas = matriz[0].length;
        
        //SE ESTABLECE EL INICIO Y EL FIN DE LA MATRIZ
        int inicio = 0;
        
        //CANTIDAD DE ELEMENTOS EN LA MATRIZ 
        int fin = (filas * columnas)-1;
        
        // BANDERA QUE INDICA SI EL VALOR FUE ENCONTRADO O NO EN LA MATRIZ
        boolean encontrado = false;
        
        
        //SE REALIZA UNA REPETICION MIENTRAS LA MATRIZ POSEA AL MENOS UN ELEMENTO
        while(inicio <= fin){
            
            //SE DEDUCE EL PUNTO MEDIO DEL ARREGLO
            int medio = (inicio +  fin )/2;
            
            //SE SIMULA EL ARREGLO BIDIMENSIONAL SOMO UN ARREGLO UNIDEMSIONAL
            int f = medio / columnas;//¿CUAL FILA ES? (CUANTAS FILAS COMPLETAS EXISTEN ANTES DEL PUNTO MEDIO
            int c = medio % columnas;//¿CUAL COLUMNA ES?(POSICION EXACTA DE LA COLUMNA
            
            //SE EVALUA LA BANDERA COMO VERDADERA DEBIDO A QUE, SE ENCONTRO EL VALOR BUSCADO
            if(matriz[f][c] == objetivo){
                System.out.println("En la matriz el elemento encontrado esta posicion [" + f +"]" + c +"]");
                
                encontrado = true;
                break;
                //SE EVALUA SI EL VALOR DEL PUNTO MEDIO ES MENOR QUE EL VALOR BUSCADO
            }else if(matriz[f][c]< objetivo){
                inicio = medio + 1;
                //ENTONCES EL VALOR DEL PUNTO MEDIO ENCONTRADO ES MAYOR
            }else{
                fin = medio - 1;
            }
        }//FIN DEL WHILE
        //SE EVALUA LA BANDERA POR SI ACASO NO SE ENCONTRO NINGUN VALOR
        if(encontrado == false){
            //SE IMPRIME LA SALIDA EN CONSOLA
            System.out.println("El elemento buscado no ha sido encontrado en la matriz");
        }
        
    }//FIN DEL METODO buscarEnteroMatriz
    
    
    
}
