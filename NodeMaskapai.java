public class NodeMaskapai {
    Maskapai data;
    NodeMaskapai next;

    public NodeMaskapai(Maskapai data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
