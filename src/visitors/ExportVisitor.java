package visitors;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;

public class ExportVisitor implements DocumentVisitor {
    private final StringBuilder exportLog = new StringBuilder();
    private final String targetFormat;

    public ExportVisitor(String targetFormat) {
        this.targetFormat = targetFormat;
    }

    @Override
    public void visit(TextDocument document) {
        exportLog.append(String.format("Exporting '%s' (%d pages, %d words) to %s format\n",
                document.getName(),
                document.getPageCount(),
                document.getWordCount(),
                targetFormat));
    }

    @Override
    public void visit(SpreadsheetDocument document) {
        exportLog.append(String.format("Exporting '%s' (%d sheets, %d formulas) to %s format\n",
                document.getName(),
                document.getSheetCount(),
                document.getFormulaCount(),
                targetFormat));
    }

    @Override
    public void visit(PresentationDocument document) {
        String animations = document.hasAnimations() ? "with animations" : "without animations";
        exportLog.append(String.format("Exporting '%s' (%d slides, %s) to %s format\n",
                document.getName(),
                document.getSlideCount(),
                animations,
                targetFormat));
    }

    public String getExportLog() {
        return exportLog.toString();
    }
}