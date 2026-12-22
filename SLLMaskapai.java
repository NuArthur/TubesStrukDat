public class SLLMaskapai {
    NodeMaskapai head;

    public void insertSorted(Maskapai maskapai) {
        NodeMaskapai nn = new NodeMaskapai(maskapai);
        String kode = maskapai.getKode();

        if (head == null) {
            head = nn;
        } else if (kode.compareToIgnoreCase(head.data.getKode()) < 0) {
            nn.next = head;
            head = nn;
            return;
        } else {
            NodeMaskapai current = head;
            while (current.next != null && kode.compareToIgnoreCase(current.next.data.getKode()) > 0) {
                current = current.next;
            }
            nn.next = current.next;
            current.next = nn;
        }
    }

    public NodeMaskapai search(String kode) {
        NodeMaskapai current = head;
        while (current != null) {
            if (current.data.getKode().equalsIgnoreCase(kode)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void printList() {
        NodeMaskapai current = head;
        while (current != null) {
            System.out.println(current.toString() + "");
            current = current.next;
        }
    }
}
