import java.util.Scanner;

public class CiftYonluListe {

    class Dugum {
        int veri;
        Dugum onceki;
        Dugum sonraki;

        Dugum(int veri) {
            this.veri = veri;
            onceki = null;
            sonraki = null;
        }
    }

    Dugum bas = null;

    void menu(Scanner input) {

        int secim;

        do {
            System.out.println("\n=== CIFT YONLU BAGLI LISTE ===");
            System.out.println("1- Eleman Ekle");
            System.out.println("2- Eleman Sil");
            System.out.println("3- Listeyi Yazdir");
            System.out.println("4- Ana Menuye Don");
            System.out.println("==============================");


            System.out.print("Seciminiz: ");
            secim = input.nextInt();

            switch (secim) {

                case 1:
                    System.out.print("Eklenecek sayi: ");
                    int sayi = input.nextInt();
                    ekle(sayi);
                    break;

                case 2:
                    System.out.print("Silinecek sayi: ");
                    int silinecek = input.nextInt();
                    sil(silinecek);
                    break;

                case 3:
                    yazdir();
                    break;

                case 4:
                    System.out.println("Ana menuye donuluyor...\n\n");
                    break;

                default:
                    System.out.println("Hatali secim!");
                    break;
            }

        } while (secim != 4);
    }

    void ekle(int veri) {

        Dugum yeni = new Dugum(veri);

        if (bas == null) {
            bas = yeni;
        } else {
            Dugum gezici = bas;

            while (gezici.sonraki != null) {
                gezici = gezici.sonraki;
            }

            gezici.sonraki = yeni;
            yeni.onceki = gezici;
        }

        System.out.println("Eleman eklendi.");
    }

    void sil(int veri) {

        if (bas == null) {
            System.out.println("Liste bos!");
            return;
        }

        Dugum gezici = bas;

        while (gezici != null && gezici.veri != veri) {
            gezici = gezici.sonraki;
        }

        if (gezici == null) {
            System.out.println("Eleman bulunamadi!");
            return;
        }

        if (gezici.onceki == null) {
            bas = gezici.sonraki;
        } else {
            gezici.onceki.sonraki = gezici.sonraki;
        }

        if (gezici.sonraki != null) {
            gezici.sonraki.onceki = gezici.onceki;
        }

        System.out.println("Eleman silindi.");
    }

    void yazdir() {

        if (bas == null) {
            System.out.println("Liste bos!");
            return;
        }

        Dugum gezici = bas;

        while (gezici != null) {
            System.out.print(gezici.veri + " <-> ");
            gezici = gezici.sonraki;
        }

        System.out.println("null");
    }
}
