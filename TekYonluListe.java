import java.util.Scanner;

public class TekYonluListe {

    class Dugum {
        int veri;
        Dugum sonraki;

        Dugum(int veri) {
            this.veri = veri;
            sonraki = null;
        }
    }

    Dugum bas = null;
    //bas: listenin ilk düğümünü tutar
    //sonraki: bir sonraki düğümü gösterir
    //gecici: liste üzerinde ilerlememizi sağlar

    void menu(Scanner input) {

        int secim;

        do {
            System.out.println("\n=== TEK YONLU BAGLI LISTE ===");
            System.out.println("1- Eleman Ekle");
            System.out.println("2- Eleman Sil");
            System.out.println("3- Listeyi Yazdir");
            System.out.println("4- Ana Menuye Don");
            System.out.println("=============================");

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
            Dugum gecici = bas;

            while (gecici.sonraki != null) {
                gecici = gecici.sonraki;
            }

            gecici.sonraki = yeni;
        }

        System.out.println("Eleman eklendi.");
    }

    void sil(int veri) {

        if (bas == null) {
            System.out.println("Liste bos!");
            return;
        }

        if (bas.veri == veri) {
            bas = bas.sonraki;
            System.out.println("Eleman silindi.");
            return;
        }

        Dugum gecici = bas;

        while (gecici.sonraki != null &&
                gecici.sonraki.veri != veri) {
            gecici = gecici.sonraki;
        }

        if (gecici.sonraki == null) {
            System.out.println("Eleman bulunamadi!");
        } else {
            gecici.sonraki = gecici.sonraki.sonraki;
            System.out.println("Eleman silindi.");
        }
    }

    void yazdir() {

        if (bas == null) {
            System.out.println("Liste bos!");
            return;
        }

        Dugum gecici = bas;

        while (gecici != null) {
            System.out.print(gecici.veri + " -> ");
            gecici = gecici.sonraki;
        }

        System.out.println("null");
    }
}
