package documents;

import visitors.DocumentVisitor;

public class SpreadsheetDocument implements Document {
    private final String name;
    private final double size;
    private final int sheetCount;
    private final int formulaCount;

    public SpreadsheetDocument(String name, double size, int sheetCount, int formulaCount) {
        this.name = name;
        this.size = size;
        this.sheetCount = sheetCount;
        this.formulaCount = formulaCount;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getSize() {
        return size;
    }

    public int getSheetCount() {
        return sheetCount;
    }

    public int getFormulaCount() {
        return formulaCount;
    }
}