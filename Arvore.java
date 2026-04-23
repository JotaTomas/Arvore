import java.util.*;

class Node {
    int value;
    Node left, right;

    Node(int value) {
        this.value = value;
    }
}

class BST {
    Node root;

    // Inserção
    Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.value)
            root.left = insert(root.left, value);
        else if (value > root.value)
            root.right = insert(root.right, value);
        return root;
    }

    // Remoção
    Node remove(Node root, int value) {
        if (root == null) return null;

        if (value < root.value) {
            root.left = remove(root.left, value);
        } else if (value > root.value) {
            root.right = remove(root.right, value);
        } else {
            // achou o nó
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // dois filhos
            Node min = findMin(root.right);
            root.value = min.value;
            root.right = remove(root.right, min.value);
        }
        return root;
    }

    Node findMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // Percursos
    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.value + " ");
            inOrder(node.right);
        }
    }

    void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.value + " ");
        }
    }

    void levelOrder() {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            System.out.print(current.value + " ");

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BST tree = new BST();
        Random rand = new Random();

        // Sorteia 20 números únicos
        Set<Integer> numbers = new LinkedHashSet<>();
        while (numbers.size() < 20) {
            numbers.add(rand.nextInt(101)); // 0 a 100
        }

        System.out.println("Números sorteados:");
        for (int n : numbers) {
            System.out.print(n + " ");
            tree.root = tree.insert(tree.root, n);
        }

        System.out.println("\n\n--- Percursos ---");

        System.out.print("Pré-ordem: ");
        tree.preOrder(tree.root);

        System.out.print("\nIn-ordem: ");
        tree.inOrder(tree.root);

        System.out.print("\nPós-ordem: ");
        tree.postOrder(tree.root);

        System.out.print("\nEm nível: ");
        tree.levelOrder();

        // Remover 5 elementos aleatórios
        List<Integer> list = new ArrayList<>(numbers);
        Collections.shuffle(list);

        System.out.println("\n\nRemovendo 5 elementos:");
        for (int i = 0; i < 5; i++) {
            int val = list.get(i);
            System.out.print(val + " ");
            tree.root = tree.remove(tree.root, val);
        }

        System.out.println("\n\n--- Após remoção ---");

        System.out.print("Pré-ordem: ");
        tree.preOrder(tree.root);

        System.out.print("\nIn-ordem: ");
        tree.inOrder(tree.root);

        System.out.print("\nPós-ordem: ");
        tree.postOrder(tree.root);

        System.out.print("\nEm nível: ");
        tree.levelOrder();
    }
}