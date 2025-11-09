package main;

import documents.TextDocument;
import documents.SpreadsheetDocument;
import documents.PresentationDocument;
import visitors.SizeCalculatorVisitor;
import visitors.ExportVisitor;
import visitors.ReportGeneratorVisitor;
import visitors.ValidationVisitor;
import collection.DocumentCollection;

public class DocumentManagementSystem {

    public static void main(String[] args) {
        DocumentCollection collection = new DocumentCollection();

        collection.addDocument(new TextDocument("Report.docx", 2.5, 5000, 15));
        collection.addDocument(new TextDocument("Article.txt", 0.8, 2000, 5));
        collection.addDocument(new SpreadsheetDocument("Budget.xlsx", 3.2, 5, 120));
        collection.addDocument(new SpreadsheetDocument("Data.csv", 1.5, 1, 0));
        collection.addDocument(new PresentationDocument("Pitch.pptx", 15.0, 25, true));
        collection.addDocument(new PresentationDocument("Training.pptx", 8.5, 40, false));

        System.out.println("📚 Document Management System");
        System.out.println("Total documents: " + collection.getDocumentCount());
        System.out.println("=" .repeat(50) + "\n");

        SizeCalculatorVisitor sizeCalculator = new SizeCalculatorVisitor();
        collection.acceptVisitor(sizeCalculator);
        System.out.printf("💾 Total size of all documents: %.2f MB\n\n",
                sizeCalculator.getTotalSize());

        ReportGeneratorVisitor reportGenerator = new ReportGeneratorVisitor();
        collection.acceptVisitor(reportGenerator);
        System.out.println(reportGenerator.generateReport());

        System.out.println("=" .repeat(50));
        System.out.println("📤 EXPORT OPERATIONS TO PDF");
        System.out.println("=" .repeat(50));
        ExportVisitor pdfExporter = new ExportVisitor("PDF");
        collection.acceptVisitor(pdfExporter);
        System.out.println(pdfExporter.getExportLog());

        System.out.println("=" .repeat(50));
        System.out.println("🔍 VALIDATION RESULTS");
        System.out.println("=" .repeat(50));
        ValidationVisitor validator = new ValidationVisitor();
        collection.acceptVisitor(validator);
        System.out.println(validator.getValidationReport());

        System.out.println("=" .repeat(50));
        System.out.println("📤 EXPORT OPERATIONS TO HTML");
        System.out.println("=" .repeat(50));
        ExportVisitor htmlExporter = new ExportVisitor("HTML");
        collection.acceptVisitor(htmlExporter);
        System.out.println(htmlExporter.getExportLog());
    }
}