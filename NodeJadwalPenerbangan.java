public class NodeJadwalPenerbangan {
    Penerbangan data;
    NodeJadwalPenerbangan left;
    NodeJadwalPenerbangan right;

    public NodeJadwalPenerbangan(Penerbangan data) {
        this.data = data;
        this.left = null;
        this.left = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
