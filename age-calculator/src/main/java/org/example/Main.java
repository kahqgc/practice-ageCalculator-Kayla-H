package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("How old are you?");
        int userAge = input.nextInt();
        int till100 = 100-userAge;
        System.out.println("You are " + till100 + " years from reaching 100 yeas old!");
        input.close();
    }
}