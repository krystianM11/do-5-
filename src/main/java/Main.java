import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int liczba;
        int suma = 0;

        do {
            System.out.print("Podaj liczbę: ");
            liczba = scanner.nextInt();

            if (liczba != 5) {
                suma = suma + liczba;
            }

        } while (liczba != 5);

        System.out.println("Suma liczb: " + suma);

        scanner.close();
    }
}



/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int liczba;
        int suma = 0;

        do {
            System.out.print("Podaj liczbę: ");
            liczba = scanner.nextInt();

            suma = suma + liczba;   // zawsze dodajemy, także 5

        } while (liczba != 5);      // kończymy gdy padnie 5

        System.out.println("Suma liczb: " + suma);

        scanner.close();
    }
}





*/