import java.util.Scanner;

public class JadwalPenerbanganMaskapai {
    static Scanner sc = new Scanner(System.in);
    static SLLMaskapai daftarMaskapai = new SLLMaskapai();
    static BSTJadwalPenerbangan jadwal = new BSTJadwalPenerbangan();

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n=== JADWAL PENERBANGAN MASKAPAI ====");
            System.out.println("1. Tambah maskapai");
            System.out.println("2. Tampilkan semua maskapai");
            System.out.println("3. Tambah penerbangan");
            System.out.println("4. Tampilkan penerbangan per maskapai");
            System.out.println("5. Cari penerbangan");
            System.out.println("6. Ubah jam berangkat"); // delay momentos
            System.out.println("7. Batalkan penerbangan");
            System.out.println("8. Tampilkan seluruh jadwal (urutan jam)");
            System.out.println("9. Tampilkan jadwal pada rentang jam");
            System.out.println("10. Penerbangan paling awal");
            System.out.println("11. Maskapai dengan penerbangan terbanyak");
            System.out.println("12. Cari penerbangan alternatif");
            System.out.println("0. Keluar");
            pilihan = bacaAngka("Pilih menu: ", 0, 11);

            switch (pilihan) {
                case 1 -> tambahMaskapai();
                case 2 -> daftarMaskapai.printList();
                case 3 -> tambahPenerbangan();
                case 4 -> tampilPenerbanganMaskapai();
                case 5 -> cariPenerbangan();
                case 6 -> ubahJam();
                case 7 -> batalPenerbangan();
                case 8 -> jadwal.inOrder();
                case 9 -> tampilRentang();
                case 10 -> tampilTerawal();
                case 11 -> maskapaiTerbanyak();
                case 12 -> cariAlternatif();
                default -> System.out.println("Program selesai!");
            }
        } while (pilihan != 0);
    }

    static String bacaTeks(String label) {
        while (true) {
            System.out.println(label);
            String teks = sc.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Input tidak boleh kosong");
        }
    }

    static int bacaAngka(String label, int min, int maks) {
        while (true) {
            try {
                int angka = Integer.parseInt(bacaTeks(label));
                if (angka >= min && angka <= maks) {
                    return angka;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Masukkan angka " + min + " sampai " + maks);
        }
    }

    // memeriksa maskapai, kalo list nya kosong maka search nya akan meelempar
    // exception
    static Jam bacaJam(String label) {
        System.out.println(label);
        int jam = bacaAngka(" Jam (0-23): ", 0, 23);
        int menit = bacaAngka(" Menit (0-59): ", 0, 59);
        return new Jam(jam, menit);
    }

    static NodeMaskapai pilihMaskapai() {
        if (daftarMaskapai.isEmpty()) {
            System.out.println("Tidak ada maskapai");
            return null;
        }
        NodeMaskapai node = daftarMaskapai.search(bacaTeks("Kode maskapai: "));
        if (node == null) {
            System.out.println("Maskapai tidak ditemukan");
        }
        return node;
    }

    // mencari nomor penerbangan di semua maskapai
    static NodeMaskapai pemilik(String nomor) {
        NodeMaskapai current = daftarMaskapai.head;
        while (current != null) {
            SLLPenerbangan list = current.data.getPenerbangan();
            if (!list.isEmpty() && list.search(nomor) != null) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    static void tambahMaskapai() {
        String kode = bacaTeks("Kode maskapai: ");
        if (!daftarMaskapai.isEmpty() && daftarMaskapai.search(kode) != null) {
            System.out.println("Kode maskapai sudah dipakai");
            return;
        }
        String nama = bacaTeks("Nama maskapai: ");
        String negara = bacaTeks("Negara: ");
        daftarMaskapai.insertSorted(new Maskapai(kode, nama, negara));
    }

    static void tambahPenerbangan() {
        NodeMaskapai maskapai = pilihMaskapai();
        if (maskapai == null) {
            return;
        }
        String nomor = bacaTeks("Nomor penerbangan: ");
        if (pemilik(nomor) != null) {
            System.out.println("Nomor penerbangan sudah dipakai");
            return;
        }
        String tujuan = bacaTeks("Tujuan: ");
        Jam jam = bacaJam("Jam berangkat: ");
        int kapasitas = bacaAngka("Kapasitas: ", 1, 1000);

        // objek yang sama akan disimpan di MLL dan BST
        Penerbangan p = new Penerbangan(nomor, tujuan, jam.jam, jam.menit, kapasitas);
        peringatanBentrok(p);
        maskapai.data.getPenerbangan().insertSorted(p);
        jadwal.insertSorted(p);
    }

    static void tampilPenerbanganMaskapai() {
        NodeMaskapai maskapai = pilihMaskapai();
        if (maskapai == null) {
            return;
        }
        SLLPenerbangan list = maskapai.data.getPenerbangan();
        if (list.isEmpty()) {
            System.out.println("Tidak ada penerbangan");
            return;
        }
        list.printList();
    }

    static void cariPenerbangan() {
        String nomor = bacaTeks("Nomor penerbangan: ");
        NodeMaskapai maskapai = pemilik(nomor);
        if (maskapai == null) {
            System.out.println("Penerbangan tidak ditemukan");
            return;
        }
        System.out.println(maskapai);
        System.out.println(maskapai.data.getPenerbangan().search(nomor));
    }

    static void ubahJam() {
        String nomor = bacaTeks("Nomor penerbangan: ");
        NodeMaskapai maskapai = pemilik(nomor);
        if (maskapai == null) {
            System.out.println("Penerbangan tidak ditemukan");
            return;
        }
        SLLPenerbangan list = maskapai.data.getPenerbangan();
        Penerbangan p = list.search(nomor).data;
        Jam jam = bacaJam("Jam berangkat baru:");

        // harus dihapus sebelum jam diubah, karena jam adalah kunci urutan
        list.delete(p); // lepas dari MLL
        jadwal.delete(p); // lepas dari BST
        p.setJamBerangkat(jam.jam, jam.menit); // ubah jam
        peringatanBentrok(p); // peringatan kalo ada jadwal bentrok
        list.insertSorted(p); // masukkan lagi ke MLL
        jadwal.insertSorted(p); // masukkan lagi ke BST
    }

    static void batalPenerbangan() {
        String nomor = bacaTeks("Nomor penerbangan: ");
        NodeMaskapai maskapai = pemilik(nomor);
        if (maskapai == null) {
            System.out.println("Penerbangan tidak ditemukan");
            return;
        }
        SLLPenerbangan list = maskapai.data.getPenerbangan();
        Penerbangan p = list.search(nomor).data;
        list.delete(p);
        jadwal.delete(p);
    }

    static void tampilRentang() {
        Jam awal = bacaJam("Batas awal:");
        Jam akhir = bacaJam("Batas akhir:");
        if (akhir.sebelum(awal)) {
            System.out.println("Batas akhir tidak boleh sebelum batas awal");
            return;
        }
        jadwal.rentangJam(awal, akhir);
    }

    static void tampilTerawal() {
        NodeJadwalPenerbangan node = jadwal.terkecil();
        System.out.println(node == null ? "Tidak ada penerbangan" : node.toString());
    }

    static void peringatanBentrok(Penerbangan baru) {
        NodeMaskapai m = daftarMaskapai.head;
        while (m != null) {
            NodePenerbangan n = m.data.getPenerbangan().head;
            while (n != null) {
                int selisih = Math.abs(n.data.getJamBerangkat().toMenit()
                        - baru.getJamBerangkat().toMenit());
                if (selisih < 30) {
                    System.out.println("PERINGATAN: slot bentrok dengan " + n.data.getNomorPenerbangan()
                            + " (" + n.data.getJamBerangkat() + ")");
                }
                n = n.next;
            }
            m = m.next;
        }
    }

    static void maskapaiTerbanyak() {
        int terbanyak = 0;
        NodeMaskapai m = daftarMaskapai.head;
        while (m != null) {
            terbanyak = Math.max(terbanyak, daftarMaskapai.jumlahPenerbangan(m));
            m = m.next;
        }
        if (terbanyak == 0) {
            System.out.println("Tidak ada penerbangan");
            return;
        }

        // kalo sama sama banyak, semua maskapai dengan jumlah yang sama akan
        // ditampilkan
        m = daftarMaskapai.head;
        while (m != null) {
            if (daftarMaskapai.jumlahPenerbangan(m) == terbanyak) {
                System.out.println(m);
                System.out.println("Jumlah penerbangan: " + terbanyak);
                System.out.println("Tujuan paling sering: " + daftarMaskapai.tujuanTerbanyak(m));
            }
            m = m.next;
        }
    }

    static void cariAlternatif() {
        String nomor = bacaTeks("Nomor penerbangan: ");
        NodeMaskapai asal = pemilik(nomor);
        if (asal == null) {
            System.out.println("Penerbangan tidak ditemukan");
            return;
        }
        String tujuan = asal.data.getPenerbangan().search(nomor).data.getTujuan();
        boolean ada = false;
        NodeMaskapai m = daftarMaskapai.head;
        while (m != null) {
            NodePenerbangan n = m.data.getPenerbangan().head;
            while (m != asal && n != null) {
                if (n.data.getTujuan().equalsIgnoreCase(tujuan)) {
                    System.out.println(m.data.getNama() + " - " + n.data);
                    ada = true;
                }
                n = n.next;
            }
            m = m.next;
        }
        if (!ada) {
            System.out.println("Tidak ada alternatif dari maskapai lain");
        }
    }
}
