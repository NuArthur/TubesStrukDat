public class SLLMaskapai {
    NodeMaskapai head;

    public void insertSorted(Maskapai maskapai) {
        NodeMaskapai nn = new NodeMaskapai(maskapai);
        String kode = maskapai.getKode();

        if (isEmpty()) {
            head = nn;
            System.out.println("Maskapai berhasil ditambah");
            return;
        } else if (kode.compareToIgnoreCase(head.data.getKode()) < 0) {
            nn.next = head;
            head = nn;
            System.out.println("Maskapai berhasil ditambah");
            return;
        } else {
            NodeMaskapai current = head;
            while (current.next != null && kode.compareToIgnoreCase(current.next.data.getKode()) > 0) {
                current = current.next;
            }
            nn.next = current.next;
            current.next = nn;
            System.out.println("Maskapai berhasil ditambah");
            return;
        }
    }

    public NodeMaskapai search(String kode) {
        if(isEmpty()){
            System.out.println("Tidak ada maskapai");
            return null;
        }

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
        if(isEmpty()){
            System.out.println("Tidak ada maskapai");
            return;
        }

        NodeMaskapai current = head;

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
