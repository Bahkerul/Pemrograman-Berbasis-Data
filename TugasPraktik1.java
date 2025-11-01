import java.util.LinkedList;

public class TugasPraktik1 {
    public static void main(String[] args) {

        int StrukturBaris = 10;
        System.out.println("Nilai StrukturBaris: " + StrukturBaris);

        String KataBaru = "Deklarasi tipe data String";
        System.out.println("Isi variabel KataBaru: " + KataBaru);

        int[] empatAngka = {7, 10, 20, 23};
        System.out.print("Isi array empatAngka: ");
        for (int angka : empatAngka) {
            System.out.print(angka + " ");
        }
        System.out.println();

        String[][] Angka = {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };
        System.out.println("Isi array dua dimensi Angka:");
        for (int i = 0; i < Angka.length; i++) {
            for (int j = 0; j < Angka[i].length; j++) {
                System.out.print(Angka[i][j] + "\t");
            }
            System.out.println();
        }

        LinkedList<Integer> listAngka = new LinkedList<>();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);
        System.out.println("Isi LinkedList listAngka: " + listAngka);
    }
}
