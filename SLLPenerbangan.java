public class SLLPenerbangan {
    NodePenerbangan head;

    public void insertSorted(Penerbangan penerbangan) {
        NodePenerbangan nn = new NodePenerbangan(penerbangan);
        NodePenerbangan current = head;

        if (isEmpty()) {
            head = nn;
            return;
        } else if (nn.data.getJamBerangkat().sebelum(current.data.getJamBerangkat())) {
            nn.next = head;
            head = nn;
            return;
        } else {
            while (current.next != null && !nn.data.getJamBerangkat().sebelum(current.next.data.getJamBerangkat())) {
                current = current.next;
            }
            nn.next = current.next;
            current.next = nn;
        }
    }

    public NodePenerbangan search(String nomorPenerbangan) {
        if(isEmpty()){
            System.out.println("Tidak ada penerbangan");
            return null;
        }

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
        if(isEmpty()){
            System.out.println("Tidak ada penerbangan");
            return;
        }

        NodePenerbangan current = head;

        if(current.data.getNomorPenerbangan().equalsIgnoreCase(nomorPenerbangan)){
            head = current.next;
            current.next = null;
            return;
        }

        while (current.next != null) {
            if (current.next.data.getNomorPenerbangan().equalsIgnoreCase(nomorPenerbangan)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }

        return;
    }

    public void printList() {
        if(isEmpty()){
            System.out.println("Tidak ada penerbangan");
            return;
        }

        NodePenerbangan current = head;

        while (current != null) {
            System.out.println(current.toString() + "");
            current = current.next;
        }
    }

    public boolean isEmpty(){
        if(head == null){
            return true;
        }
        return false;
    }
}
