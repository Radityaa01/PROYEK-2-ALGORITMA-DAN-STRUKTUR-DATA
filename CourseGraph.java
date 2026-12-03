public class CourseGraph {
    public static class VertexNode {
        public MataKuliah mk;
        public VertexNode next;

        public VertexNode(MataKuliah mk) {
            this.mk = mk;
            this.next = null;
        }
    }

    public VertexNode head;
    public VertexNode tail;

    public CourseGraph() {
        this.head = null;
        this.tail = null;
    }

    public void addVertex(MataKuliah mk) {
        VertexNode newNode = new VertexNode(mk);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public MataKuliah findByKode(String kode) {
        VertexNode current = head;
        while (current != null) {
            if (current.mk.kode.equalsIgnoreCase(kode.trim())) {
                return current.mk;
            }
            current = current.next;
        }
        return null;
    }

    public void addPrerequisiteEdge(String kodePrasyarat, String kodeTujuan) {
        MataKuliah tujuan = findByKode(kodeTujuan);
        if (tujuan != null) {
            tujuan.daftarPrasyarat.add(kodePrasyarat);
        }
    }
}