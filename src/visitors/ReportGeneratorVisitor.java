package visitors;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;

public class ReportGeneratorVisitor implements DocumentVisitor {
    private final StringBuilder report = new StringBuilder();
    private int textDocCount = 0;
    private int spreadsheetCount = 0;
    private int presentationCount = 0;

    @Override
    public void visit(TextDocument document) {
        textDocCount++;
        report.append(String.format("📄 Text: %s (%.2f MB, %d pages)\n",
                document.getName(),
                document.getSize(),
                document.getPageCount()));
    }

    @Override
    public void visit(SpreadsheetDocument document) {
        spreadsheetCount++;
        report.append(String.format("📊 Spreadsheet: %s (%.2f MB, %d sheets)\n",
                document.getName(),
                document.getSize(),
                document.getSheetCount()));
    }

    @Override
    public void visit(PresentationDocument document) {
        presentationCount++;
        report.append(String.format("📽️ Presentation: %s (%.2f MB, %d slides)\n",
                document.getName(),
                document.getSize(),
                document.getSlideCount()));
    }

    public String generateReport() {
        StringBuilder fullReport = new StringBuilder();
        fullReport.append("=== DOCUMENT REPORT ===\n\n");
        fullReport.append(report);
        fullReport.append("\n=== STATISTICS ===\n");
        fullReport.append(String.format("Text documents: %d\n", textDocCount));
        fullReport.append(String.format("Spreadsheets: %d\n", spreadsheetCount));
        fullReport.append(String.format("Presentations: %d\n", presentationCount));
        fullReport.append(String.format("Total documents: %d\n",
                textDocCount + spreadsheetCount + presentationCount));
        return fullReport.toString();
    }
}