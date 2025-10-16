package lesson3;

import java.util.Random;
import java.util.Scanner;

public class RockerTask {
    public static void main(String[] args) {
        // запустили ракету в космос, она бесконечно летает
        // чтобы прервать её полет и вернуть на Землю
        // илоту нужно вести код - число от 0 до 10
        // проблема - код обновляется, когда ракета сделает порлный круг
        // когда пилот отгадывает число - полет прерывается

        int pilotInput;
        int secretCode;
        int attempt = 3;
        Random random = new Random(); // генерирует случайное число
        Scanner scanner = new Scanner(System.in);

        // while (true) - бесконечный цикл
        while (true) {
            secretCode = random.nextInt(10);
            System.out.println("Ракета начала новый круг");
            System.out.println("Введите код для отправки домой");
            pilotInput = scanner.nextInt();
            if(pilotInput == secretCode) {
                System.out.println("Мы летим домой!");
                break; // полный выход из цикла
            }
            attempt--;
            if(attempt==0) {
                System.out.println("Сработа система самоуничтожения");
                break;
            }
        }
    }
}
