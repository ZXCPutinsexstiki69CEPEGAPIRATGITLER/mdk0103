package lesson1;

public class FirstClass {
    public static void main(String[] args) {
        String name = "КРУТОЙ";
        System.out.println("СЕРЕГА ПИРАТ " + name);
        System.out.println("СВАСТОН ЯРИКОВИЧ");
        // тип данных Integer - елое число (-2_147_483_648 - 2_147_483_648)
        // тип данных Byte (-128 - 127)
        // тип данных Short (-32768 - 32767)
        // тип данных Long
        // целое число

        int a = 21;
        int b = 7;
        System.out.println(a / b); // целочисленное деление
        System.out.println(a % b); // остаток по модулю

        // числлор с плавающей точкой - тип данных Float и Double
        // float (32 бит = 4 байт)
        // double (64 бит = 8 байт)

        double c = 0.4;
        double f = 0.9;
        System.out.println(c+f);

        // логический тип данных
        // booble  (32 бит) - true, false

        int d = 55;
        int t = 90;
        System.out.println(d >= t);
        System.out.println(d == t); // равенство
        System.out.println(d != t); // неравно

        // константы
        // в отличие от переменных константа может преобрести значение один раз
        // в JAVA константа всегда КАПСОМ

        final int LIMIT = 5;

        // символьный тип char (один символ)
        // char - динарныве ковычки - String - двойные
        // \n - перевод строки
        // \t - табуляция

        System.out.println('\n');
        System.out.println("ХАЙ ВЛАДОС");
        System.out.println('\u2691');
        System.out.println('\u260E');
    }
}