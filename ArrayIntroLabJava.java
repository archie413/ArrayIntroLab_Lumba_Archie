/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrayintrolab.java;

/**
 *
 * @author Student
 */
public class ArrayIntroLabJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
//FOR LOOP       
    int[] number1 = {10, 20, 30, 40, 50};
    System.out.println("\nArray elements Are:");
    for(int i = 0; i < number1.length; i++) {
    System.out.println("Element " + (i+1) + ": " + number1[i]);
    }

    
//WHILE LOOP
    int[] number2 = {10, 20, 30, 40, 50};
    System.out.println("\nArray Elements Are:");
    int i = 0;

    while(i < number2.length) {
    System.out.println("Element " + (i+1) + ": " + number2[i]);
    i++;
    }

    
//DO-WHILE LOOP
    int[] number3 = {10, 20, 30, 40, 50};
    System.out.println("\nArray Elements Are:");
    int j = 0;

    do {
    System.out.println("Element " + (j+1) + ": " + number3[j]);
    j++;
    } while(j < number3.length);

    
//SUM
   int[] number4 = {10,20,30,40,50};
   int sum = 0; 
        for (int k = 0; k < number4.length; k++) {
        sum += number4[k];
        }
        System.out.println("\nThe Sum of all the integers: " + sum);
  
//LARGEST INTEGER 
    int[] number5 = {10,20,30,40,50};
    int largest = number5[0];

    for (int l = 1; l < number5.length; l++) {            
    if (number5[l] > largest) {
    largest = number5[l];
        }
    }
    System.out.println("\nThe largest integer in the array is: " + largest);

//ARRAY IN REVERSE ORDER
    int[] number6 = {10, 20, 30, 40, 50};
    System.out.println("\nReverse order of the array are: ");
    
    for (int m = number6.length - 1 ; m >= 0; m--) {
    System.out.println(number6[m]);         
        }
    }
}

