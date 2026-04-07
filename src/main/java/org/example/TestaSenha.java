package org.example;

import java.util.Scanner;

public class TestaSenha {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua senha: ");
        String senha = sc.nextLine();

        try {
            validarSenha(senha);
            System.out.println("Senha valida!");
        } catch (SenhaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

     private static void validarSenha(String senha){
         if(senha.length()<8) {
             throw new SenhaInvalidaException("A senha deve ter no minimo 8 caracteres");
         }

         boolean temNumero = false;
         boolean temMaiuscula = false;
         boolean temSimbolo = false;
         String simbolos = "@#$%!*&?^~";

         for (char c : senha.toCharArray()) {
         if (Character.isDigit(c)) temNumero = true;
         if (Character.isUpperCase(c)) temMaiuscula = true;
         if (simbolos.indexOf(c) >= 0) temSimbolo = true;
         }
         if (temNumero && temMaiuscula && temSimbolo) {
             System.out.println("Senha valida!");
         }
         else {
             throw new SenhaInvalidaException("Senha invalida! A senha deve ter uma letra maiuscula, um numero e um desses simbolos (@#$%!*&?^~)");
         }
     }





    }
