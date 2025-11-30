import java.util.Scanner;

class Node {
    int value;
    Node left;
    Node right;

    public Node(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}

class BinarySearchTree {
    Node root;

    public void insert(int value) {
        root = insertRecursive(root, value);
    }

    private Node insertRecursive(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }

        if (value < current.value) {
            current.left = insertRecursive(current.left, value);
        } else if (value > current.value) {
            current.right = insertRecursive(current.right, value);
        }
        
        return current;
    }

    public void search(int value) {
        System.out.println("\n🔎 Buscando: " + value);
        searchRecursive(root, value);
    }

    private boolean searchRecursive(Node current, int value) {
        if (current == null) {
            System.out.println("   ❌ NÃO ENCONTRADO! O número " + value + " não está na árvore.");
            return false;
        }

        System.out.print("   -> Visitando: " + current.value);

        if (value == current.value) {
            System.out.println(" ✅ ENCONTRADO!");
            return true;
        }

        if (value < current.value) {
            System.out.println(" (" + value + " < " + current.value + " -> Esquerda)");
            return searchRecursive(current.left, value);
        } else {
            System.out.println(" (" + value + " > " + current.value + " -> Direita)");
            return searchRecursive(current.right, value);
        }
    }

    public void printInOrder() {
        System.out.print("\nÁrvore (Ordenada): ");
        printInOrderRecursive(root);
        System.out.println();
    }

    private void printInOrderRecursive(Node node) {
        if (node != null) {
            printInOrderRecursive(node.left);
            System.out.print(node.value + " ");
            printInOrderRecursive(node.right);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        int option = 0;

        System.out.println("--- SISTEMA DE ÁRVORE BINÁRIA (BST) ---");

        while (option != 4) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Inserir número");
            System.out.println("2. Buscar número");
            System.out.println("3. Ver árvore ordenada");
            System.out.println("4. Sair");
            System.out.print(">> ");
            
            try {
                option = scanner.nextInt();

                switch (option) {
                    case 1:
                        System.out.print("Digite o número para inserir: ");
                        int valInsert = scanner.nextInt();
                        bst.insert(valInsert);
                        System.out.println("Número " + valInsert + " inserido!");
                        break;
                    case 2:
                        System.out.print("Digite o número para buscar: ");
                        int valSearch = scanner.nextInt();
                        bst.search(valSearch);
                        break;
                    case 3:
                        bst.printInOrder();
                        break;
                    case 4:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite apenas números inteiros.");
                scanner.nextLine(); 
            }
        }
        scanner.close();
    }
}