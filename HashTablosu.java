import java.util.Scanner;

public class HashTablosu {

    class Dugum {
        int veri;
        Dugum sonraki;

        Dugum(int veri) {
            this.veri = veri;
            sonraki = null;
        }
    }

    Dugum[] tablo;
    int boyut;

    void menu(Scanner input) {

        System.out.print("Tablo boyutunu (mod degerini) giriniz: ");
        boyut = input.nextInt();

        if (boyut <= 0) {
            System.out.println("Tablo boyutu pozitif olmalidir!");
            return;
        }

        tablo = new Dugum[boyut];

        int secim;

        do {
            System.out.println("\n=== HASH TABLOSU ===");
            System.out.println("1- Eleman Ekle");
            System.out.println("2- Eleman Sil");
            System.out.println("3- Tabloyu Yazdir");
            System.out.println("4- Ana Menuye Don");
            System.out.println("====================");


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

    int hash(int veri) {
        return Math.floorMod(veri, boyut);
    }

    void ekle(int veri) {

        int indeks = hash(veri);

        Dugum yeni = new Dugum(veri);

        if (tablo[indeks] == null) {
            tablo[indeks] = yeni;
        } else {

            Dugum gezici = tablo[indeks];

            while (gezici != null) {

                if (gezici.veri == veri) {
                    System.out.println("Bu eleman zaten var!");
                    return;
                }

                if (gezici.sonraki == null) {
                    break;
                }

                gezici = gezici.sonraki;
            }

            gezici.sonraki = yeni;
        }

        System.out.println("Eleman eklendi. Indeks: " + indeks);
    }

    void sil(int veri) {

        int indeks = hash(veri);

        Dugum gezici = tablo[indeks];
        Dugum onceki = null;

        while (gezici != null && gezici.veri != veri) {
            onceki = gezici;
            gezici = gezici.sonraki;
        }

        if (gezici == null) {
            System.out.println("Eleman bulunamadi!");
            return;
        }

        if (onceki == null) {
            tablo[indeks] = gezici.sonraki;
        } else {
            onceki.sonraki = gezici.sonraki;
        }

        System.out.println("Eleman silindi.");
    }

    void yazdir() {

        for (int i = 0; i < boyut; i++) {

            System.out.print(i + " -> ");

            Dugum gezici = tablo[i];

            while (gezici != null) {
                System.out.print(gezici.veri + " -> ");
                gezici = gezici.sonraki;
            }

            System.out.println("null");
        }
    }
}
