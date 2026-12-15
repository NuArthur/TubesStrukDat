public class SLLMaskapai {
    NodeMaskapai head;

    public void insertSorted(Maskapai maskapai) {
        NodeMaskapai nn = new NodeMaskapai(maskapai);
        NodeMaskapai current = head;

        if (head == null) {
            nn.next = null;
            head = nn;
            return;
        }  else if(Integer.parseInt(nn.data.getKode()) < Integer.parseInt(current.data.getKode())){
            nn.next = head;
            head = nn;
            return;
        } else {
            while(current.next != null && Integer.parseInt(nn.data.getKode()) > Integer.parseInt(current.next.data.getKode())){
                current = current.next;
            }
            nn.next = current.next;
            current.next = nn;
        }
    }

    public NodeMaskapai search(String kode) {
    NodeMaskapai current = head;
    while (current != null) {
        if (current.data.getKode().equals(kode)) {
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
