package lesson2;

import java.util.Scanner;

public class Lesson_if {
    public static void main(String[] args) {
        // условный оператор if else
        Scanner userInput = new Scanner(System.in);
        System.out.print("Введите число: ");
        int userNumber = userInput.nextInt();
        //  if (условие)
        // команда
        if (userNumber > 0) {
            System.out.println("Положительно число");
        } else if (userNumber == 0) {
            System.out.println("Число 0");
        } else {
            System.out.println("Отрицательно число");
        }
    }
}
