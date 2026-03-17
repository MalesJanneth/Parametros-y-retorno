/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parametrosreturn;

/**
 *
 * @author TALIA MALES
 */
public class ParametrosReturn {
    public static double PromedioNotas (double a, double b, double c){
        return (a+b+c)/3;
    }
    public static int AreaRectangulo (int base, int altura){
        return (base*altura);
    }
    public static void main (String[]args){
        System.out.println("Promedio: "+PromedioNotas(8,10,9));
        System.out.println("Area rectangulo: "+AreaRectangulo(8,6));
    }
    }