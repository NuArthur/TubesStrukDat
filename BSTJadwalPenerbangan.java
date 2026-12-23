public class BSTJadwalPenerbangan {
    NodeJadwalPenerbangan root;

    public void insertSorted(Penerbangan penerbangan) {
        NodeJadwalPenerbangan nn = new NodeJadwalPenerbangan(penerbangan);
        NodeJadwalPenerbangan current = root;

        if (isEmpty()) {
            root = nn;
            return;
        } else {
            while (true) {
                if (nn.data.jamBerangkat.sebelum(current.data.jamBerangkat)) {
                    if (current.left == null) {
                        current.left = nn;
                        return;
                    }
                    current = current.left;
                } else {
                    if (current.right == null) {
                        current.right = nn;
                        return;
                    }
                    current = current.right;
                }
            }
        }
    }

    public void delete(Penerbangan penerbangan) {
        root = deleteRec(root, penerbangan);
    }

    private NodeJadwalPenerbangan deleteRec(NodeJadwalPenerbangan current, Penerbangan penerbangan) {
        if (current == null) {
            System.out.println("Penerbangan tidak ditemukan pada BST");
            return null;
        } else if (penerbangan.getJamBerangkat().sebelum(current.data.getJamBerangkat())) {
            current.left = deleteRec(current.left, penerbangan);
            return current;
        } else if (current.data.equals(penerbangan)) {
            if (current.left == null && current.right == null) {
                System.out.println("Penerbangan pada BST berhasil dihapus");
                return null;
            } else if (current.right == null) {
                NodeJadwalPenerbangan temp = current.left;
                current.left = null;
                System.out.println("Penerbangan pada BST berhasil dihapus");
                return temp;
            } else if (current.left == null) {
                NodeJadwalPenerbangan temp = current.right;
                current.right = null;
                System.out.println("Penerbangan pada BST berhasil dihapus");
                return temp;
            } else {
                NodeJadwalPenerbangan temp = terkecilRec(current.right);
                temp.right = deleteRec(current.right, temp.data);
                temp.left = current.left;
                current.left = null;
                current.right = null;
                return temp;
            }
        } else {
            current.right = deleteRec(current.right, penerbangan);
            return current;
        }
    }

    public NodeJadwalPenerbangan terkecil() {
        if (!isEmpty()) {
            return terkecilRec(root);
        }
        return null;
    }

    private NodeJadwalPenerbangan terkecilRec(NodeJadwalPenerbangan current) {
        if (current.left != null) {
            return terkecilRec(current.left);
        }
        return current;
    }

    public void inOrder() {
        if(!isEmpty()){
            inOrderSec(root);
            return;
        }
        System.out.println("Penerbangan tidak ditemukan pada BST");
    }

    private void inOrderSec(NodeJadwalPenerbangan current) {
        if(current == null){
            return;
        } 
        inOrderSec(current.left);
        System.out.println(current.data.toString());
        inOrderSec(current.right);
    }

    public void rentangJam(Jam batasAwal, Jam batasAkhir){
        if(!isEmpty()){
            rentangJam(root, batasAwal, batasAkhir);
            return;
        }
        System.out.println("Penerbangan tidak ditemukan pada BST");
    }

    private void rentangJam(NodeJadwalPenerbangan current, Jam batasAwal, Jam batasAkhir){
        if(current == null){
            return;
        } 
        rentangJam(current.left, batasAwal, batasAkhir);
        if(!current.data.getJamBerangkat().sebelum(batasAwal) && !batasAkhir.sebelum(current.data.jamBerangkat)){
                System.out.println(current.data.toString());
        }
        rentangJam(current.right, batasAwal, batasAkhir);
    }

    public boolean isEmpty() {
        if (root == null) {
            return true;
        }
        return false;
    }

}
