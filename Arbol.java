/**
 * Proyecto: Árbol Binario de Búsqueda (BST)
 * Facultad de Ingeniería en Sistemas
 * 
 * Este código implementa un BST desde cero, cumpliendo con los estándares
 * académicos para estructuras de datos.
 */

// Clase Nodo: Representa cada elemento del árbol
class Nodo {
    int valor;
    Nodo izquierdo, derecho;

    public Nodo(int valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }
}

// Clase Arbol: Gestiona la raíz y las operaciones del BST
public class Arbol {
    private Nodo raiz;

    public Arbol() {
        this.raiz = null;
    }

    // --- MÉTODO DE INSERCIÓN ---
    public void insert(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }
        if (valor < actual.valor) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        return actual;
    }

    // --- MÉTODO DE BÚSQUEDA ---
    public boolean search(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(Nodo actual, int valor) {
        if (actual == null) return false;
        if (actual.valor == valor) return true;
        
        return valor < actual.valor 
            ? buscarRecursivo(actual.izquierdo, valor) 
            : buscarRecursivo(actual.derecho, valor);
    }

    // --- MÉTODO DE ELIMINACIÓN ---
    public void delete(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) return null;

        if (valor < actual.valor) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = eliminarRecursivo(actual.derecho, valor);
        } else {
            // Caso 1 y 2: Sin hijos o un solo hijo
            if (actual.izquierdo == null) return actual.derecho;
            if (actual.derecho == null) return actual.izquierdo;

            // Caso 3: Dos hijos (sucesor in-order)
            actual.valor = encontrarMinimo(actual.derecho);
            actual.derecho = eliminarRecursivo(actual.derecho, actual.valor);
        }
        return actual;
    }

    private int encontrarMinimo(Nodo actual) {
        int min = actual.valor;
        while (actual.izquierdo != null) {
            min = actual.izquierdo.valor;
            actual = actual.izquierdo;
        }
        return min;
    }

    // --- RECORRIDOS ---
    public void inOrder() {
        System.out.print("In-Order: ");
        inOrderRec(raiz);
        System.out.println();
    }

    private void inOrderRec(Nodo nodo) {
        if (nodo != null) {
            inOrderRec(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inOrderRec(nodo.derecho);
        }
    }

    public void preOrder() {
        System.out.print("Pre-Order: ");
        preOrderRec(raiz);
        System.out.println();
    }

    private void preOrderRec(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preOrderRec(nodo.izquierdo);
            preOrderRec(nodo.derecho);
        }
    }

    public void postOrder() {
        System.out.print("Post-Order: ");
        postOrderRec(raiz);
        System.out.println();
    }

    private void postOrderRec(Nodo nodo) {
        if (nodo != null) {
            postOrderRec(nodo.izquierdo);
            postOrderRec(nodo.derecho);
            System.out.print(nodo.valor + " ");
        }
    }

    // --- MÉTODO MAIN DE PRUEBA ---
    public static void main(String[] args) {
        Arbol bst = new Arbol();

        System.out.println(">>> PRUEBAS BST INGENIERÍA EN SISTEMAS <<<");
        
        // 1. Inserción de 5 valores
        int[] valores = {45, 23, 67, 12, 34};
        System.out.println("\nInsertando: 45, 23, 67, 12, 34");
        for (int v : valores) bst.insert(v);

        // 2. Mostrar recorridos
        bst.inOrder();
        bst.preOrder();
        bst.postOrder();

        // 3. Búsqueda
        System.out.println("\n¿Existe el 34? " + (bst.search(34) ? "Sí" : "No"));
        System.out.println("¿Existe el 100? " + (bst.search(100) ? "Sí" : "No"));

        // 4. Eliminación (Caso 1: Hoja 12)
        System.out.println("\nEliminando 12 (Hoja):");
        bst.delete(12);
        bst.inOrder();

        // 5. Eliminación (Caso 2: Un hijo - eliminaremos 23 que ahora tiene a 34)
        System.out.println("\nEliminando 23 (Un hijo):");
        bst.delete(23);
        bst.inOrder();

        System.out.println("\nEstructura final verificada.");
    }
}
