package lesson3;

public class LessonWhile {
    public static void main(String[] args) {
        // циклы: while, for, do-while
        // while
        int sum = 0;
        sum = sum + 1;
        sum = sum + 2;
        sum = sum + 3;

        int i = 1;
        while (i <= 5 ) { //while (условие) - словие выхода из цикла
            System.out.println("Шаг №" + i);
            i++; // i = i + 1 - незабывае5м увеличить счётчиу!
        }

        // бесконечный цикл
        //while (true) {
        //    System.out.println("Я вечный");
        //}

        int countBown = 10;
        while (countBown >= 1 ) {
            System.out.println("До старта осталось " + countBown + " Секунд");
            countBown--;
        }
        System.out.println("Полетели!");

    }
}
