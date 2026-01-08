import java.util.Scanner;

public class Main {
    public static int sumaCyfr(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumaCyfr(n / 10);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("podaj liczbę: ");
        int n = scanner.nextInt();
        int wynik = sumaCyfr(n);
        System.out.println("suma cyfr: " + wynik);
    }
}
