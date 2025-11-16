public class InsertionSorter {
    int[] L = new int[7]; // (Indeks 0 tidak terpakai di logika ini)

    void insertionSort() {
        int k, temp, j;

        // Data dimulai dari indeks 1
        L[1] = 29;
        L[2] = 27;
        L[3] = 10;
        L[4] = 8;
        L[5] = 76;
        L[6] = 21;

        for (k = 2; k <= 6; k++) {
            temp = L[k];
            j = k - 1;
            System.out.println("Langkah " + (k - 1) + " (Memasukkan " + temp + "):");

            // (Logika pergeseran dan penyisipan yang diperbaiki)
            // Geser elemen yang lebih besar ke kanan
            // (j > 0 karena kita menggunakan 1-based indexing)
            while (j > 0 && temp < L[j]) {
                L[j + 1] = L[j];
                j--;
            }
            // Tempatkan 'temp' di posisi yang benar
            L[j + 1] = temp;

            // Tampilkan hasil langkah
            for (int i = 1; i <= 6; i++) {
                System.out.println(L[i] + " index:" + i);
            }
        }

        System.out.println("Hasil akhir:");
        for (int i = 1; i <= 6; i++) {
            System.out.println(L[i] + " index:" + i);
        }
    }

    public static void main(String[] args) {
        InsertionSorter sorter = new InsertionSorter();
        sorter.insertionSort();
    }
}