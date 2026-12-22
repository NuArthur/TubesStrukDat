public class NodePenerbangan {
    Penerbangan data;
    NodePenerbangan next;

    public NodePenerbangan(Penerbangan data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}