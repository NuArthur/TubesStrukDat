public class Penerbangan {
    String nomorPenerbangan;
    String tujuan;
    Jam jamBerangkat;
    int kapasitas;

    public Penerbangan(String nomorPenerbangan, String tujuan, int jam, int menit, int kapasitas) {
        this.nomorPenerbangan = nomorPenerbangan;
        this.tujuan = tujuan;
        this.jamBerangkat = new Jam(jam, menit);
        this.kapasitas = kapasitas;
    }

    public String getNomorPenerbangan() {
        return nomorPenerbangan;
    }

    public void setNomorPenerbangan(String nomorPenerbangan) {
        this.nomorPenerbangan = nomorPenerbangan;
    }

    public String getTujuan() {
        return tujuan;
    }

    public Jam getJamBerangkat() {
        return jamBerangkat;
    }

    public void setJamBerangkat(int jam, int menit) {
        jamBerangkat = new Jam(jam, menit);
    }

    public int getKapasitas() {
        return kapasitas;
    }

    @Override
    public String toString() {
        return "Penerbangan [nomorPenerbangan= " + nomorPenerbangan + ", tujuan= " + tujuan
                + ", jamBerangkat= " + jamBerangkat.toString() + ", kapasitas= " + kapasitas + "]";
    }
}