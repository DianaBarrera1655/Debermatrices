/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package debermatrices;

import java.util.Scanner;

/**
 *
 * @author Hp
 */
public class Debermatrices {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner lectura=new Scanner(System.in);
     int t[][]=new int[3][3];
     int aux;
     for (int i=0;i<3;i++){
    for (int j=0;j<3;j++){
     System.out.print("Introduzca elemento["+i+"]["+j+"]: ");
     t[i][j]=lectura.nextInt();
     }
 }
 System.out.print ("Matriz original:");
 for (int i=0;i<3;i++){
 System.out.println();
 for (int j=0;j<3;j++){
 System.out.print(t[i][j]+" ");
 }
 }
 for (int i=1;i<3;i++){
 for (int j=0;j<i;j++){
 aux=t[i][j];
 t[i][j]=t[j][i];
 t[j][i]=aux;
 }
 }
 System.out.println();
 System.out.println("---------------------");
 System.out.println ("Matriz transpuesta");
 for (int i=2;i>=0;i--){
 System.out.println();
 for (int j=0;j<3;j++){
 System.out.print(t[i][j]+" ");
 }
 }
 }
}



