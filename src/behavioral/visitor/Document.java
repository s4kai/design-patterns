package behavioral.visitor;

// Interface que define o elemento que pode ser visitado
public interface Document {
    void accept(DocumentVisitor visitor);
}