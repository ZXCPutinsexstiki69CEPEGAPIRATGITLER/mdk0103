package lesson4;

public class LessonArray {
    // массивы - контейнер элементов
    /* Массив = упорядоченный набор элементво, каждый из которых хранит
    одно значение, идентифицируются с помощью одно их нескольких индексисов
     */
    public static void main(String[] args) {
        // озданипе массива под название array на 10 целых чисел
        int[] array = new int[10];
        // создание массива под название array2 на 20 веществ чисел
        double[] array2 = new double[20];
        // оздание массива под название array3 на 5 строк
        String[] array3 = new String[5];
        // работа с ячеками массива
        // нумерация всегда начинается с 0
        // сли массив на 10 элементов, то индекс у него от 0 до 9
        array[0] = 56;
        array[5] = 426;
        array[9] = 446;
        array[8] = array[0] + array[5];

        // array.length - определяет длинну массива
        // вывод массива
        for (int i = 0; i < array.length; i++) {
            System.out.println(i+1 + " - элемент массива = " + array[i]);
        }
        // бысттрая иницивилизация массива
        int[] scores = new int[] {44, 42, 55, 21, 33, 11, 55, 22, 11, 55, 57, 3,};
        // цикл for-each
        // проход по всем элементам массива
        int sum = 0;
        for(int i : scores) {
            System.out.println("Быллы: " + i);
        }
        int max = 0;
        int min = 0;
        for (int i = 0; i < scores.length; i++) {
            if(scores[i]< min)
        System.out.println("Сумма баллов: " + sum);
        }
    }
}
