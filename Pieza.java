package com.mycompany.tetrisconsola;
public class Pieza {
  // ATRIBUTO: Aquí guardaremos la matriz de la pieza.
    // La práctica indica que cada pieza debe almacenarse en una matriz de 4X4 donde 1 representa la pieza y 0 el espacio vacío[cite: 103].
    public int[][] forma;

    // CONSTRUCTOR: El bloque de código que inicializa la pieza cuando la "invocamos".
    public Pieza(int[][] formaInicial) {
        this.forma = formaInicial;
    }
    
    // MÉTODO: La acción de rotar (dejaremos el cascarón preparado para programar la matemática después).
    public void rotar() {
        System.out.println("Aquí programaremos la transposición de la matriz.");
    }  
}
