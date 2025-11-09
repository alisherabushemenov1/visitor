package visitors;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;

public class ValidationVisitor implements DocumentVisitor {
    private final StringBuilder validationResults = new StringBuilder();
    private int validCount = 0;
    private int invalidCount = 0;

    @Override
    public void visit(TextDocument document) {
        boolean isValid = document.getSize() > 0 &&
                document.getPageCount() > 0 &&
                document.getWordCount() > 0;
        recordValidation(document.getName(), isValid, "Valid text document");
    }

    @Override
    public void visit(SpreadsheetDocument document) {
        boolean isValid = document.getSize() > 0 &&
                document.getSheetCount() > 0;
        recordValidation(document.getName(), isValid, "Valid spreadsheet");
    }

    @Override
    public void visit(PresentationDocument document) {
        boolean isValid = document.getSize() > 0 &&
                document.getSlideCount() > 0;
        recordValidation(document.getName(), isValid, "Valid presentation");
    }

    private void recordValidation(String docName, boolean isValid, String message) {
        if (isValid) {
            validCount++;
            validationResults.append(String.format("✅ %s: %s\n", docName, message));
        } else {
            invalidCount++;
            validationResults.append(String.format("❌ %s: Invalid document\n", docName));
        }
    }

    public String getValidationReport() {
        return validationResults.toString() +
                String.format("\nValid: %d | Invalid: %d\n", validCount, invalidCount);
    }
}