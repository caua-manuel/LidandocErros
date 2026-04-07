package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DivisaoComErro {
    public static void main(String[] args) {

       double n1,n2;
       Scanner sc=new Scanner(System.in);
        n1=sc.nextDouble();
        n2=sc.nextDouble();



        try{
            double div = n1 / n2;
            System.out.println(div);
        } catch(ArithmeticException e){
            System.out.println("Erro: Divisão por zero");
        }


        }
    }
