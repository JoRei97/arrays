/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrays;

/**
 *
 * @author usuario
 */
public class Arrays {

    public static void main(String[] args) {
     int[][] matriz = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9},{10, 11,12} };
// Acceso individual
System.out.println(matriz[3][1]); // Imprime 2
// Recorrido de la matriz
for
(int i = 0; i < matriz.length; i++) {
for
(int j = 0; j < matriz[i].length; j++) {
System.out.print(matriz[i][j] + " ");
} System.out.println();
} 
    }
}
