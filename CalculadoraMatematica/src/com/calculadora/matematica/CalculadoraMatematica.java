/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.matematica;

/**
 *
 * @author LENOVO
 */

import java.util.Scanner; // Importa la clase Scanner para leer datos desde la entrada estándar (teclado).

public class CalculadoraMatematica {
    
    // atributos privados para almacenar los números de la calculadora.
    private double num1;
    private double num2;
    
    // Constructor por defecto que inicializa los números en 0.
     public CalculadoraMatematica() {
         
         num1 = 0.0;
         num2 = 0.0;
     }    
     
     
// Método para establecer los números ingresados por el usuario.
    public void establecerNumeros(double num1, double num2) {
        
        this.num1 = num1; // "this" se usa para referirse al atributo de la clase.
        this.num2 = num2;
    }
    
    
    // Métodos "set" y "get" para cada número
    public void setNum1 (Double num1){
        this.num1 = num1;
    }
    
    public Double getNum1 (){
    return this.num1;
    }
    
    public void setNum2 (Double num2){
        this.num2 = num2;
    }
    
    public Double getNum2 (){
    return this.num2;
    }

    
    // // Método que suma los dos números y devuelve el resultado.
        public double sumar() {
        double sumar = num1 + num2;
        return sumar;
    }
        
     //  Método que resta los dos números y devuelve el resultado.
        public double restar() {
        double restar = num1 - num2;
        return restar;
    }
        
        
//  Método que multiplica los dos números y devuelve el resultado.
        public double multi() {
        double multi = num1 * num2;
        return multi;
    }
        
        
//  Método que divide los dos números y devuelve el resultado.
        public double division() {
        double division = num1 / num2;
        return division;
    }
        
    public static void main (String []args){
    Scanner entrada = new Scanner(System.in); // Crea un objeto Scanner para leer por teclado.
    CalculadoraMatematica calc = new CalculadoraMatematica(); // Crea una instancia de la calculadora.
    int opcion; // Variable para almacenar la opción elegida por el usuario.
    
    
   do { // Ciclo do-while que muestra el menú mientras el usuario no elija la opción 0 que es la opción de salir.
            System.out.println("\n--- MENÚ DE CALCULADORA ---");
            System.out.println("1. Ingresar números");
            System.out.println("2. Sumar");
            System.out.println("3. Restar");
            System.out.println("4. Multiplicar");
            System.out.println("5. Dividir");
            System.out.println("0. Salir");    
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt(); // Lee la opción del usuario.
          
       // Estructura switch para ejecutar la opción seleccionada.
       switch (opcion) {
           
        case 1: pedirNumeros(entrada,calc); // Llama al método para ingresar números.
        break;
        case 2: 
            System.out.println("La suma es " +calc.sumar());
        break;
        case 3:
            System.out.println("La resta es " +calc.restar());
        break;
        case 4:
            System.out.println("La multiplicación es " +calc.multi());
         break;
        case 5:
            if  (calc.getNum2() ==0){ // Esto es para que no se pueda dividir entre 0.
            System.out.println("No puedes dividir entre 0");
        break;
            }
            System.out.println("La division es de" +calc.division());
        case 6:
            return;    
       }
    }
    
    while (opcion != 0); // El menú se repite hasta que el usuario ingrese 0.
    
           
  }
    
   // Método que pide al usuario ingresar dos números y los establece en la calculadora.
    public static void pedirNumeros (Scanner num, CalculadoraMatematica calc){
        System.out.println("Numero 1:");
        double num1 = num.nextDouble();
        System.out.println("Numero 2:");
        double num2 = num.nextDouble();
        calc.establecerNumeros(num1,num2);
        
    }
 }
