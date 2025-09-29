package org.example;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("membresia SMARTFIT🤼");
        System.out.println("*****************");
       //Objetivo: crear un software que permita
        //ingreso con nombre y usuario
        //solo tres intentos
        //si no logra ingresar correctamente lo bloquee

        //1. simulando los datos de BD
        String nombreGuardadoBD= "elprofe1989";
        String contraseñaGuardadaBD= "admin123";

        //capturando los datos del usuario:

        //3. comparar los datos coinciden o no

        //4. contador de opciones (intentos)
        Integer contador=0;
        while(contador<3){
            Scanner leerTeclado=new Scanner(System.in);
            System.out.println("1.digita tu usuario");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2.digita tu contraseña");
            String contraseñaDigitada=leerTeclado.nextLine();

            if (nombreGuardadoBD.equals(nombreDigitado)&& contraseñaGuardadaBD.equals(contraseñaDigitada)){
                System.out.println("bienvenido");
                break;

            }else {
                System.out.println("no puedes ingresar");
                contador++;
            }
        }
    }
}