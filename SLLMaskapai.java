import java.util.HashMap;
import java.util.Map;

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
        if (isEmpty()) {
            throw new IllegalArgumentException("Tidak ada maskapai");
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

    public int jumlahPenerbangan(NodeMaskapai maskapai) {
        if (maskapai == null) {
            throw new IllegalArgumentException("Tidak ada maskapai");
        }

        SLLPenerbangan penerbangan = maskapai.data.getPenerbangan();
        NodePenerbangan current = penerbangan.head;
        int jumlah = 0;

        while (current != null) {
            jumlah += 1;
            current = current.next;
        }
        return jumlah;
    }

    public String tujuanTerbanyak(NodeMaskapai maskapai) {
        if (maskapai == null) {
            throw new IllegalArgumentException("Tidak ada maskapai");
        }

        String tujuan = "";
        SLLPenerbangan penerbangan = maskapai.data.getPenerbangan();
        NodePenerbangan current = penerbangan.head;
        HashMap<String, Integer> count = new HashMap<>();

        if (penerbangan.isEmpty()) {
            throw new IllegalArgumentException("Tidak ada penerbangan");
        } else {
            while (current != null) {
                int countTemp = count.getOrDefault(current.data.getTujuan().toUpperCase().trim(), 0);
                count.put(current.data.getTujuan().toUpperCase().trim(), countTemp += 1);
                current = current.next;
            }
            for (Map.Entry<String, Integer> entry : count.entrySet()) {
                if (tujuan.equalsIgnoreCase("")) {
                    tujuan = entry.getKey();
                } else {
                    if (count.getOrDefault(tujuan, 0) < entry.getValue()) {
                        tujuan = entry.getKey();
                    }
                }
            }
            return tujuan;
        }
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("Tidak ada maskapai");
            return;
        }

        NodeMaskapai current = head;

        while (current != null) {
            System.out.println(current.toString() + "");
            current = current.next;
        }
    }

    public boolean isEmpty() {
        if (head == null) {
            return true;
        }
        return false;
    }
}
