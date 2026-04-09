import java.util.Scanner;

class Node {
    String studentId;
    String name;
    double marks;
    String ranking;
    Node left, right;

    public Node(String studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
        this.ranking = getRanking(marks);
        this.left = null;
        this.right = null;
    }

    private String getRanking(double marks) {
        if (marks >= 9.0) return "Excellent";
        else if (marks >= 7.5) return "Very Good";
        else if (marks >= 6.5) return "Good";
        else if (marks >= 5.0) return "Medium";
        else return "Fail";
    }
}

class BinarySearchTree {
    Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    public void insert(String id, String name, double marks) {
        if (marks < 0 || marks > 10) {
            throw new IllegalArgumentException("Marks must be between 0 and 10!");
        }
        if (search(id) != null) {
            throw new IllegalArgumentException("Student ID " + id + " already exists!");
        }
        root = insertRec(root, id, name, marks);
    }

    private Node insertRec(Node node, String id, String name, double marks) {
        if (node == null) return new Node(id, name, marks);
        if (marks <= node.marks) {
            node.left = insertRec(node.left, id, name, marks);
        } else {
            node.right = insertRec(node.right, id, name, marks);
        }
        return node;
    }

    public Node search(String id) {
        return searchRec(root, id);
    }

    private Node searchRec(Node node, String id) {
        if (node == null) return null;
        if (id.equals(node.studentId)) return node;
        Node leftResult = searchRec(node.left, id);
        if (leftResult != null) return leftResult;
        return searchRec(node.right, id);
    }

    public void delete(String id) {
        if (search(id) == null) {
            throw new IllegalArgumentException("Student ID " + id + " not found!");
        }
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node node, String id) {
        if (node == null) return null;
        if (id.equals(node.studentId)) {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node minNode = findMin(node.right);
            node.studentId = minNode.studentId;
            node.name = minNode.name;
            node.marks = minNode.marks;
            node.ranking = minNode.ranking;
            node.right = deleteRec(node.right, minNode.studentId);
        } else {
            node.left = deleteRec(node.left, id);
            node.right = deleteRec(node.right, id);
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public void edit(String id, String newName, double newMarks) {
        if (newMarks < 0 || newMarks > 10) {
            throw new IllegalArgumentException("Marks must be between 0 and 10!");
        }
        delete(id);
        insert(id, newName, newMarks);
    }

    public void displayAll() {
        if (root == null) {
            System.out.println("No students in the system.");
            return;
        }
        System.out.println("\n===== STUDENT LIST (Sorted by Marks - Ascending) =====");
        System.out.printf("%-10s %-20s %-8s %-12s%n", "ID", "Name", "Marks", "Ranking");
        System.out.println("--------------------------------------------------");
        inorder(root);
        System.out.println("======================================================");
    }

    private void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.printf("%-10s %-20s %-8.1f %-12s%n",
                node.studentId, node.name, node.marks, node.ranking);
        inorder(node.right);
    }
}

public class Main {
    static BinarySearchTree bst = new BinarySearchTree();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== STUDENT MANAGEMENT SYSTEM (BST) ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Sort & Display All");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": addStudent(); break;
                    case "2": editStudent(); break;
                    case "3": deleteStudent(); break;
                    case "4": searchStudent(); break;
                    case "5": bst.displayAll(); break;
                    case "6": running = false; break;
                    default: System.out.println("Invalid choice!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        System.out.println("Program exited safely. Exit code 0.");
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Marks (0-10): ");
        double marks = Double.parseDouble(scanner.nextLine());
        bst.insert(id, name, marks);
        System.out.println("Student added successfully!");
    }

    static void editStudent() {
        System.out.print("Enter Student ID to edit: ");
        String id = scanner.nextLine();
        System.out.print("Enter new Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new Marks (0-10): ");
        double marks = Double.parseDouble(scanner.nextLine());
        bst.edit(id, name, marks);
        System.out.println("Student updated successfully!");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();
        bst.delete(id);
        System.out.println("Student deleted successfully!");
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();
        Node result = bst.search(id);
        if (result == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("\n===== STUDENT FOUND =====");
            System.out.printf("ID: %s | Name: %s | Marks: %.1f | Ranking: %s%n",
                    result.studentId, result.name, result.marks, result.ranking);
        }
    }
}