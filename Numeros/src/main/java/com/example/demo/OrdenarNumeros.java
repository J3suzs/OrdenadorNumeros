package com.example.demo;

public class OrdenarNumeros {

    public int[] ordenarNumeros(int[] numeros) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (numeros[i] < numeros[j]) {
                    int num = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = num;
                }
            }
        }
        return numeros;
    }
}