package de.thws.u22.ü5;

public interface Visitor<T> {
	public void visit(Baum.Knoten<T> curr);
}
