/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.palindromorecursivo;

/**
 *
 * @author s8435
 */
public class PalindromoRecursivo {

    public static boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }
        String limpia = texto.toLowerCase().replaceAll("\\s+", "");
        if (limpia.isEmpty()) {
            return true;
        }
        return esPalindromoRec(limpia, 0, limpia.length() - 1);
    }

    private static boolean esPalindromoRec(String texto, int izq, int der) {
        if (izq >= der) {
            return true;
        }
        if (texto.charAt(izq) != texto.charAt(der)) {
            return false;
        }
        return esPalindromoRec(texto, izq + 1, der - 1);
    }

    public static void main(String[] args) {
        String[] pruebas = {
            "reconocer",
            "radar",
            "Radar",
            "Anita lava la tina",
            "java",
            "",
            null
        };

        for (String palabra : pruebas) {
            if (palabra == null || palabra.trim().isEmpty()) {
                System.out.println("Entrada nula o vacía -> resultado: " + esPalindromo(palabra));
            } else {
                System.out.println("Palabra: \"" + palabra + "\" -> ¿es palíndromo? " + esPalindromo(palabra));
            }
        }
    }
}

