package visitors;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;

public class SizeCalculatorVisitor implements DocumentVisitor {
    private double totalSize = 0.0;

    @Override
    public void visit(TextDocument document) {
        totalSize += document.getSize();
    }

    @Override
    public void visit(SpreadsheetDocument document) {
        totalSize += document.getSize();
    }

    @Override
    public void visit(PresentationDocument document) {
        totalSize += document.getSize();
    }

    public double getTotalSize() {
        return totalSize;
    }

    public void reset() {
        totalSize = 0.0;
    }
}
