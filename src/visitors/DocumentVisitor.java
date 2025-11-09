package visitors;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;

public interface DocumentVisitor {
    void visit(TextDocument document);
    void visit(SpreadsheetDocument document);
    void visit(PresentationDocument document);
}