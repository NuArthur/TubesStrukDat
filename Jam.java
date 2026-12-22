public class Jam {
    int jam;
    int menit;

    public Jam(int jam, int menit) {
        setJam(jam);
        setMenit(menit);
    }

    public void setJam(int jam) {
        if (jam < 0 || jam > 23) {
            throw new IllegalArgumentException("Jam harus 0-23");
        }
        this.jam = jam;
    }

    public void setMenit(int menit) {
        if (menit < 0 || menit > 59) {
            throw new IllegalArgumentException("Menit harus 0-59");
        }
        this.menit = menit;
    }

    public int toMenit() {
        return jam * 60 + menit;
    }

    public boolean sebelum(Jam jamLain) {
        return toMenit() < jamLain.toMenit();
    }

    @Override
    public String toString() {
        return String.format("%02d.%02d", jam, menit);
    }
}
