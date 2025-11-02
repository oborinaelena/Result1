import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Курс доллара: ");
        double rate = scanner.nextDouble();

        System.out.print("Количество рублей: ");
        double rubles = scanner.nextDouble();

        double dollars = rubles / rate;

        // Округление до 2 знаков после запятой
        dollars = Math.round(dollars * 100.0) / 100.0;

        System.out.println("Итого: " + String.format("%.2f", dollars) + " долларов");
    }
}