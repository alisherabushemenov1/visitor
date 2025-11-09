package documents;

import visitors.DocumentVisitor;

public class TextDocument implements Document {
    private final String name;
    private final double size;
    private final int wordCount;
    private final int pageCount;

    public TextDocument(String name, double size, int wordCount, int pageCount) {
        this.name = name;
        this.size = size;
        this.wordCount = wordCount;
        this.pageCount = pageCount;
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

    public int getWordCount() {
        return wordCount;
    }

    public int getPageCount() {
        return pageCount;
    }
}