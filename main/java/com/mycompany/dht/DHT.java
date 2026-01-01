package com.mycompany.dht;

import java.util.*;

public class DHT {

    static int m;                 // nombre de bits → taille anneau = 2^m
    static int ringSize;         // 2^m
    static List<Integer> nodes;  // liste des noeuds connectés (triée)

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===============================
        // 1. Lire les données
        // ===============================
        System.out.print("Donnez m (taille adressage) : ");
        m = sc.nextInt();
        ringSize = (int) Math.pow(2, m);
        sc.nextLine();

        System.out.print("Donnez la liste des noeuds (ex: 10,10,12,0): ");  
        String[] parts = sc.nextLine().split(",");
        nodes = new ArrayList<>();

        for (String p : parts)
            nodes.add(Integer.parseInt(p.trim()));

        Collections.sort(nodes);

        System.out.print("Nœud initiateur de la recherche : ");
        int startNode = sc.nextInt();

        System.out.print("Clé recherchée : ");
        int key = sc.nextInt();

        System.out.println("\n==========================");
        System.out.println("TABLES DE FINGERS (Chord)");
        System.out.println("==========================");

        // ===============================
        // 2. Afficher les finger tables
        // ===============================
        for (int n : nodes) {
            printFingerTable(n);
        }

        System.out.println("\n==========================");
        System.out.println("RECHERCHE DE LA CLE : " + key);
        System.out.println("==========================");

        // ===============================
        // 3. Lookup Chord et affichage du chemin
        // ===============================
        int destination = lookup(startNode, key);

        System.out.println("\n=== Résultat final ===");
        System.out.println("Successeur correct de la clé " + key + " = " + destination);
    }

    // ==========================================================
    // Fonction pour trouver le successeur correct (Chord)
    // ==========================================================
    static int findSuccessor(int key) {
        for (int n : nodes) {
            if (key <= n)
                return n;
        }
        return nodes.get(0); // wrap around
    }

    // ==========================================================
    // Calcul d’un finger d’un nœud
    // ==========================================================
    static int finger(int node, int i) {
        int value = (node + (int) Math.pow(2, i - 1)) % ringSize;
        return findSuccessor(value);
    }

    // ==========================================================
    // Afficher la finger table d’un nœud
    // ==========================================================
    static void printFingerTable(int node) {
        System.out.println("\nFinger table du nœud " + node + ":");
        for (int i = 1; i <= m; i++) {
            int f = finger(node, i);
            System.out.println("  finger[" + i + "] = succ(" + (node + (int) Math.pow(2, i - 1)) % ringSize + ") = " + f);
        }
    }

    // ==========================================================
    // Recherche Chord (lookup) avec affichage du chemin
    // ==========================================================0
static int lookup(int currentNode, int key) {
    System.out.println("Départ de " + currentNode);
    Set<Integer> visited = new HashSet<>(); // éviter les cycles

    while (true) {

        if (visited.contains(currentNode)) {
            // boucle détectée → le seul nœud possible est lui-même
            System.out.println("⚠ Boucle détectée → seul nœud possible : " + currentNode);
            return currentNode;
        }
        visited.add(currentNode);

        int succ = findSuccessor(key);
        
        // 1) Vérification directe : key appartient à succ
        if (succ != currentNode) {
            System.out.println("--> Clé trouvée. Successeur correct = " + succ);
            return succ;
        }

        // 2) Chercher un finger qui AVANCE réellement
        int nextHop = -1;
        for (int i = m; i >= 1; i--) {
            int f = finger(currentNode, i);
            if (f > currentNode && f <= key) {
                nextHop = f;
                break;
            }
        }

        // 3) Si aucun finger utile, aller au successeur
        if (nextHop == -1) {
            nextHop = findSuccessor(currentNode + 1);
        }

        // 4) Si aucun progrès = fin
        if (nextHop == currentNode) {
            System.out.println("--> Aucun saut possible. Le nœud correct = " + currentNode);
            return currentNode;
        }

        System.out.println("→ Saut vers " + nextHop);
        currentNode = nextHop;
    }
}

}




satatic public viod lookup(currentnode , int key ){
set<integer> visite = hashset<>()
while(true){
if(visited.contains(currentNode)){}
}
}