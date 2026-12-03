public class StringList {
    public static class Node {
        public String data;
        public Node next;

        public Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public int size;

    public StringList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void add(String data) {
        if (data == null || data.trim().isEmpty()) return;
        Node newNode = new Node(data.trim());
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public boolean contains(String target) {
        Node current = head;
        while (current != null) {
            if (current.data.equalsIgnoreCase(target.trim())) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public String joinWithComma() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}