package lesson3;

public class Elevator {
    public static void main(String[] args) {
        // 70 этажей небоскреб
        // росторная 5-уровневая парковка
        int floor;
        for (floor = -5; floor <= 70; floor++ ) {
            if (floor == 0) {
                continue;
            }
            System.out.println("Этаж: " + floor);
        }
    }
}
