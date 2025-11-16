package Tugas2;

import java.util.Arrays;

public class PengurutPegawai {

    static class Pegawai {
        String nip;
        String nama;

        public Pegawai(String nip, String nama) {
            this.nip = nip;
            this.nama = nama;
        }

        @Override
        public String toString() {
            return "[NIP: " + this.nip + ", Nama: " + this.nama + "]";
        }
    }

    public static void insertionSort(Pegawai[] L, String sortBy, String sortOrder) {
        int n = L.length;

        for (int k = 1; k < n; k++) {
            Pegawai temp = L[k];
            int j = k - 1;

            while (j >= 0) {
                int perbandingan;

                if (sortBy.equalsIgnoreCase("NIP")) {
                    perbandingan = temp.nip.compareTo(L[j].nip);
                } else {
                    perbandingan = temp.nama.compareTo(L[j].nama);
                }

                boolean geser = false;

                if (sortOrder.equalsIgnoreCase("ASC")) {
                    if (perbandingan < 0) {
                        geser = true;
                    }
                } else {
                    if (perbandingan > 0) {
                        geser = true;
                    }
                }

                if (geser) {
                    L[j + 1] = L[j];
                    j--;
                } else {
                    break;
                }
            }
            L[j + 1] = temp;
        }
    }

    public static void tampilArray(Pegawai[] L, String judul) {
        System.out.println("--- " + judul + " ---");
        for (Pegawai p : L) {
            System.out.println(p);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Pegawai[] dataPegawai = {
                new Pegawai("19004", "Budi"),
                new Pegawai("19002", "Zahra"),
                new Pegawai("19005", "Andi"),
                new Pegawai("19001", "Chandra"),
                new Pegawai("19003", "Eka")
        };

        tampilArray(dataPegawai, "Data Awal");

        Pegawai[] dataNipAsc = Arrays.copyOf(dataPegawai, dataPegawai.length);
        insertionSort(dataNipAsc, "NIP", "ASC");
        tampilArray(dataNipAsc, "Urut berdasarkan NIP (Ascending)");

        Pegawai[] dataNipDesc = Arrays.copyOf(dataPegawai, dataPegawai.length);
        insertionSort(dataNipDesc, "NIP", "DESC");
        tampilArray(dataNipDesc, "Urut berdasarkan NIP (Descending)");

        Pegawai[] dataNamaAsc = Arrays.copyOf(dataPegawai, dataPegawai.length);
        insertionSort(dataNamaAsc, "NAMA", "ASC");
        tampilArray(dataNamaAsc, "Urut berdasarkan NAMA (Ascending)");

        Pegawai[] dataNamaDesc = Arrays.copyOf(dataPegawai, dataPegawai.length);
        insertionSort(dataNamaDesc, "NAMA", "DESC");
        tampilArray(dataNamaDesc, "Urut berdasarkan NAMA (Descending)");
    }
}