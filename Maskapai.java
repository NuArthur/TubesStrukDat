public class Maskapai {
    String kode;
    String nama;
    String negara;

    public Maskapai(String kode, String nama, String negara) {
        this.kode = kode;
        this.nama = nama;
        this.negara = negara;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNegara() {
        return negara;
    }

    public void setNegara(String negara) {
        this.negara = negara;
    }

    @Override
    public String toString() {
        return "Maskapai [kode=" + kode + ", nama=" + nama + ", negara=" + negara + "]";
    }
}
