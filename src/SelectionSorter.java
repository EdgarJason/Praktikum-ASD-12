public class SelectionSorter {
    int[] L = {25, 27, 10, 8, 76, 21};

    void selectionSort() {
        int i, j, jmax, temp, u = 5;

        while (u >= 0) {
            jmax = 0;
            // (Catatan: loop 'k' dimulai dari 1 di kode asli,
            // ini akan melewatkan pengecekan indeks 0)
            // Loop ini seharusnya dari k = 0
            for (int k = 0; k <= u; k++) {
                if (L[k] > L[jmax]) {
                    jmax = k;
                }
            }

            temp = L[u];
            L[u] = L[jmax];
            L[jmax] = temp;
            u--;

            // melihat hasil tiap langkah
            System.out.println("Langkah:");
            for (i = 0; i <= 5; i++) {
                System.out.println(L[i] + " index:" + (i + 1));
            }
        }

        System.out.println("Hasil akhir:");
        for (i = 0; i <= 5; i++) {
            System.out.println(L[i] + " index:" + (i + 1));
        }
    }

    public static void main(String[] args) {
        SelectionSorter sorter = new SelectionSorter();
        sorter.selectionSort();
    }
}