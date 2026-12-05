import java.util.Scanner;

public class Main{
    public static void main (String[] args)
    {
        Scanner input = new Scanner(System.in);

        int secim;
        do {
            System.out.println("\t========================");
            System.out.println("\t======= ANA MENU =======");
            System.out.println("\t========================\n");
            System.out.println("1- TEK YONLU BAGLI LISTE");
            System.out.println("2- CIFT YOMLU BAGLI LISTE");
            System.out.println("3- AGAC");
            System.out.println("4- HASH TABLOSU");
            System.out.println("5- CIKIS \n");

            System.out.print("SECİMİNİZ: ");
            secim = input.nextInt();

            switch (secim) {

                case 1:
                    TekYonluListe liste = new TekYonluListe();
                    liste.menu(input);
                    break;

                case 2:
                    CiftYonluListe liste2 = new CiftYonluListe();
                    liste2.menu(input);
                    break;

                case 3:
                    Agac agac = new Agac();
                    agac.menu(input);
                    break;

                case 4:
                    HashTablosu hash = new HashTablosu();
                    hash.menu(input);
                    break;

                case 5:
                    System.out.println("PROGRAMDAN CIKILIYORR...");
                    System.out.println("==== CIKIS YAPILDI ====");
                    break;

                default:
                    System.out.println("!! HATALI SECIM !!");
                    System.out.println("ANA MENU'YE DONULUYOR...\n\n");
                    break;
            }

        }
        while (secim != 5);

    }
}