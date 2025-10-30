//// Baum.java
//
//import Klausuraufgaben.Baum.SizeVisitor;
//import Klausuraufgaben.Baum.Visitor;
//
//public class Baum<E extends Comparable<E>> {
//
//    public static class Knoten<E> {
//        Knoten<E> left;
//        Knoten<E> right;
//        E content;
//
//        public Knoten(E content) {
//            this.content = content;
//        }
//    }
//
//    private Knoten<E> root;
//
//    // Einfügen eines Knotens (Binary Search Tree Logik)
//    public void einfuegen(E content) {
//        root = einfuegenRekursiv(root, content);
//    }
//
//    private Knoten<E> einfuegenRekursiv(Knoten<E> current, E content) {
//        if (current == null) {
//            return new Knoten<>(content);
//        }
//        if (content.compareTo(current.content) < 0) {
//            current.left = einfuegenRekursiv(current.left, content);
//        } else {
//            current.right = einfuegenRekursiv(current.right, content);
//        }
//        return current;
//    }
//
//    // Traversierung öffentlich starten
//    protected void traversiere(Visitor<E> visitor) {
//        if (root == null) return;
//        else traversiere(root, visitor);
//    }
//
//    // Inorder Traversierung
//    protected void traversiere(Knoten<E> current, Visitor<E> visitor) {
//        if (current.left != null) traversiere(current.left, visitor);
//        visitor.visit(current);
//        if (current.right != null) traversiere(current.right, visitor);
//    }
//
//    // Size-Berechnung mithilfe von Visitor
//    public int size() {
//        SizeVisitor<E> visitor = new SizeVisitor<>();
//        traversiere(visitor);
//        return visitor.getAnzahl();
//    }
//}
//
