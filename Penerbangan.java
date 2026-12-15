public class Penerbangan {
    String nomorPenerbangan;
    String tujuan;
    int jamBerangkat;
    int kapasitas;

    public Penerbangan(String nomorPenerbangan, String tujuan, int jamBerangkat, int kapasitas) {
        this.nomorPenerbangan = nomorPenerbangan;
        this.tujuan = tujuan;
        this.jamBerangkat = jamBerangkat;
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

    public void setTujuan(String tujuan) {
        this.tujuan = tujuan;
    }

    public int getJamBerangkat() {
        return jamBerangkat;
    }

    public void setJamBerangkat(int jamBerangkat) {
        this.jamBerangkat = jamBerangkat;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    @Override
    public String toString() {
        return "Penerbangan [nomorPenerbangan=" + nomorPenerbangan + ", tujuan=" + tujuan
                + ", jamBerangkat=" + jamBerangkat + ", kapasitas=" + kapasitas + "]";
    }
}