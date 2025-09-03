/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package lyon.berry;

/**
 *
 * @author bruno
 */
public class Trece {
    
    public static void imprimirPrecios(double[] precios, int indice) {
        if (indice < precios.length) { // condición de parada
            System.out.println("Precio: $" + precios[indice]);
            imprimirPrecios(precios, indice + 1); // llamada recursiva
        }
    }
    
    public static void main(String args[]) {
        
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        // b. Mostrar precios originales con recursión
        System.out.println("Precios originales:");
        imprimirPrecios(precios, 0);

        // c. Modificar el precio del tercer producto (índice 2)
        precios[2] = 129.99;

        // d. Mostrar precios modificados con recursión
        System.out.println("Precios modificados:");
        imprimirPrecios(precios, 0);
    }
}
