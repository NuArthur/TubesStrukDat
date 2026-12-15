public class NodePenerbangan {
    Penerbangan data;
    NodePenerbangan left;
    NodePenerbangan right;

    public NodePenerbangan(Penerbangan data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}