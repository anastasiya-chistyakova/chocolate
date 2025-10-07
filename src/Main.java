import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите свои деньги: ");
        int dengi = scanner.nextInt();

        System.out.print("Сколько стоит шоколадка? ");
        int price = scanner.nextInt();

        System.out.print("Сколько оберток для обмена? ");
        int wrap = scanner.nextInt();

        int totalChocolate = getMaxChocolates(dengi, price, wrap);
        System.out.println("Макс шоколадок: " + totalChocolate);
    }

    public static int getMaxChocolates(int money, int price, int wrap) {
        int chocolates = money / price;
        int wrappers = chocolates;

        while (wrappers >= wrap) {
            int newChocolates = wrappers / wrap;
            chocolates += newChocolates;
            wrappers = wrappers % wrap + newChocolates;
        }

        return chocolates;
    }
}