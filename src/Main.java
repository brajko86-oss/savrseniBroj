import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("odaberite opciju unosa provjere savršenog broja: \n" +
                "L - unos liste brojeva \n" +
                "B - unos jednog broja \n" +
                "Q - ako želite izaći iz programa");

        char tipUnosa = Character.toUpperCase(sc.next().charAt(0));
        if (tipUnosa == 'L') {
            System.out.println("Koliko brojeva želite provjeriti");

            int indexBrojeva = sc.nextInt();
            int[] listaBrojeva = new int[indexBrojeva];
            for (int i = 0; i < indexBrojeva; i++) {
                listaBrojeva[i] = indexBrojeva;
                System.out.println("unesite " + (i + 1) + ". broj za provjeru: ");
                isSavrseniBroj(sc);
            }
        } else if (tipUnosa == 'B') {
            System.out.println("Unesite željeni broj: ");
            isSavrseniBroj(sc);
        } else if (tipUnosa == 'Q') {
            System.out.println("ugodan ostatak dana");
        }
        else {
            System.out.println("neočekivani znak, molimo pokušati ponovo");
        }
    }

    public static void isSavrseniBroj(Scanner sc) {
        int broj = 0;
        while (!sc.hasNextInt()) {
            System.out.println("Pogrešan unos! Molim unesite broj.");
            sc.next();}
        broj = sc.nextInt();
        int sumaTemp = 0;

        for (int temp = 1; temp < broj; temp++) {
            if (broj % temp == 0) {
                sumaTemp += temp;
            }
        }
        if (sumaTemp == broj) {
            System.out.println(broj + " je savršeni broj");
        } else {
            System.out.println(broj + " NIJE savršeni broj");
        }
    }
}

