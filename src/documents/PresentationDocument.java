package documents;

import visitors.DocumentVisitor;

public class PresentationDocument implements Document {
    private final String name;
    private final double size;
    private final int slideCount;
    private final boolean hasAnimations;

    public PresentationDocument(String name, double size, int slideCount, boolean hasAnimations) {
        this.name = name;
        this.size = size;
        this.slideCount = slideCount;
        this.hasAnimations = hasAnimations;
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

    public int getSlideCount() {
        return slideCount;
    }

    public boolean hasAnimations() {
        return hasAnimations;
    }
}