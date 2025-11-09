package documents;

import visitors.DocumentVisitor;

public interface Document {
    void accept(DocumentVisitor visitor);
    String getName();
    double getSize();
}