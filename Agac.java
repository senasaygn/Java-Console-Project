import java.util.Scanner;

public class Agac {

    class Dugum {
        int veri;
        Dugum sol;
        Dugum sag;

        Dugum(int veri) {
            this.veri = veri;
            sol = null;
            sag = null;
        }
    }

    Dugum kok = null;

    void menu(Scanner input) {

        int secim;

        do {
            System.out.println("\n=== AGAC MENU ===");
            System.out.println("1- Eleman Ekle");
            System.out.println("2- Eleman Sil");
            System.out.println("3- Inorder Yazdir");
            System.out.println("4- Ana Menuye Don");
            System.out.println("=================");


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
                    kok = sil(kok, silinecek);
                    break;

                case 3:
                    inorder(kok);
                    System.out.println();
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

        if (kok == null) {
            kok = yeni;
            return;
        }

        Dugum gezici = kok;

        while (true) {

            if (veri < gezici.veri) {

                if (gezici.sol == null) {
                    gezici.sol = yeni;
                    break;
                } else {
                    gezici = gezici.sol;
                }

            } else if (veri > gezici.veri) {

                if (gezici.sag == null) {
                    gezici.sag = yeni;
                    break;
                } else {
                    gezici = gezici.sag;
                }

            } else {
                System.out.println("Bu eleman zaten var!");
                return;
            }
        }

        System.out.println("Eleman eklendi.");
    }

    Dugum sil(Dugum dugum, int veri) {

        if (dugum == null) {
            System.out.println("Eleman bulunamadi!");
            return null;
        }

        if (veri < dugum.veri) {
            dugum.sol = sil(dugum.sol, veri);

        } else if (veri > dugum.veri) {
            dugum.sag = sil(dugum.sag, veri);

        } else {

            if (dugum.sol == null) {
                System.out.println("Eleman silindi.");
                return dugum.sag;
            }

            if (dugum.sag == null) {
                System.out.println("Eleman silindi.");
                return dugum.sol;
            }

            Dugum enKucuk = dugum.sag;

            while (enKucuk.sol != null) {
                enKucuk = enKucuk.sol;
            }

            dugum.veri = enKucuk.veri;
            dugum.sag = sil(dugum.sag, enKucuk.veri);
        }

        return dugum;
    }

    void inorder(Dugum dugum) {

        if (dugum != null) {
            inorder(dugum.sol);
            System.out.print(dugum.veri + " ");
            inorder(dugum.sag);
        }
    }
}
