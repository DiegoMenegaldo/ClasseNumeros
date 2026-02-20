package com.sptech.school;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        int[] vetorDigitado = digitarVetor();
        exibirPares(vetorDigitado);
        exibirImpares(vetorDigitado);
        somaVetor(vetorDigitado);
        somaPares(vetorDigitado);
    }

    public static int[] digitarVetor(){
        Scanner receberNumeros = new Scanner(System.in);
        int[] listaNumeros = new int[10];
        for(int i = 0; i < listaNumeros.length; i++){
            System.out.println("Digite o " + (i+1) + "°número:");
            listaNumeros[i] = receberNumeros.nextInt();
        }
        return listaNumeros;
    }

    public static void exibirPares(int[] vetorDigitado){
        System.out.println("\n Lista de pares:\n");
        for(int i=0; i < vetorDigitado.length; i++){
            if(vetorDigitado[i] % 2 == 0){
                System.out.println(vetorDigitado[i]);
            }
        }
    }

    public static void exibirImpares(int[] vetorDigitado){
        System.out.println("\n Lista de ímpares:\n");
        for(int i=0; i < vetorDigitado.length; i++){
            if(vetorDigitado[i] % 2 != 0){
                System.out.println(vetorDigitado[i]);
            }
        }
    }

    public static void somaVetor(int[] vetorDigitado){
        int soma = 0;
        for(int i = 0; i < vetorDigitado.length; i++){
            soma = soma + vetorDigitado[i];
        }
        System.out.printf("Soma de todos os números do vetor: %d \n\n", soma);
    }

    public static void somaPares(int [] vetorDigitado){
        int soma = 0;
        for(int i = 0; i < vetorDigitado.length; i++){
            if(vetorDigitado[i] % 2 == 0){
                soma = soma + vetorDigitado[i];
            }
        }
        System.out.printf("Soma de todos os números pares do vetor: %d", soma);
    }
}
