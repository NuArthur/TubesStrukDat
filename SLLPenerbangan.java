public class SLLPenerbangan {
    NodePenerbangan head;

    public void insertSorted(Penerbangan penerbangan) {
        NodePenerbangan nn = new NodePenerbangan(penerbangan);
        NodePenerbangan current = head;

        if (head == null) {
            head = nn;
            return;
        } else if (nn.data.getJamBerangkat().sebelum(current.data.getJamBerangkat())) {
            nn.next = head;
            head = nn;
            return;
        } else {
            while (current.next != null && !nn.data.getJamBerangkat().sebelum(current.data.getJamBerangkat())) {
                current = current.next;
            }
            nn.next = current.next;
            current.next = nn;
        }
    }

    public NodePenerbangan search(String nomorPenerbangan) {
        NodePenerbangan current = head;
        while (current != null) {
            if (current.data.getNomorPenerbangan().equalsIgnoreCase(nomorPenerbangan)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void delete(String nomorPenerbangan){
        NodePenerbangan current = head;

        if(current.data.getNomorPenerbangan().equalsIgnoreCase(nomorPenerbangan)){
            head = current.next;
            current.next = null;
        }
        while (current.next != null) {
            if (current.next.data.getNomorPenerbangan().equalsIgnoreCase(nomorPenerbangan)) {
                current.next = current.next.next;
                current.next.next = null;
                return;
            }
            current = current.next;
        }
        
        return;
    }

    public void printList() {
        NodePenerbangan current = head;
        while (current != null) {
            System.out.println(current.toString() + "");
            current = current.next;
        }
    }
}
