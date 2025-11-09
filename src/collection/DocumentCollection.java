package collection;

import documents.Document;
import visitors.DocumentVisitor;
import java.util.ArrayList;
import java.util.List;

public class DocumentCollection {
    private final List<Document> documents = new ArrayList<>();

    public void addDocument(Document document) {
        if (document == null) {
            throw new IllegalArgumentException("Document cannot be null");
        }
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    public void acceptVisitor(DocumentVisitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor cannot be null");
        }
        for (Document document : documents) {
            document.accept(visitor);
        }
    }

    public int getDocumentCount() {
        return documents.size();
    }

    public void clear() {
        documents.clear();
    }
}