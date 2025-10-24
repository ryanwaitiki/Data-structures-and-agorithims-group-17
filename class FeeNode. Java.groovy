class FeeNode {
    String studentId;
    double amount;
    FeeNode left, right;

    public FeeNode(String studentId, double amount) {
        this.studentId = studentId;
        this.amount = amount;
    }
}

public class FeeTracker {
    private FeeNode root;

    public void addPayment(String studentId, double amount) {
        root = insert(root, studentId, amount);
    }

    private FeeNode insert(FeeNode node, String studentId, double amount) {
        if (node == null) return new FeeNode(studentId, amount);
        if (studentId.compareTo(node.studentId) < 0)
            node.left = insert(node.left, studentId, amount);
        else
            node.right = insert(node.right, studentId, amount);
        return node;
    }

    public void displayPayments() {
        inorder(root);
    }

    private void inorder(FeeNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.studentId + " → $" + node.amount);
            inorder(node.right);
        }
    }
}
