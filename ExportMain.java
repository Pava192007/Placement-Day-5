import java.util.*;

interface Exporter {
    void export(String data);
}

class PDFExporter implements Exporter {
    public void export(String data) {
        System.out.println("Exporting as PDF:\n" + data);
    }
}

class CSVExporter implements Exporter {
    public void export(String data) {
        System.out.println("Exporting as CSV:\n" + data.replace(" ", ","));
    }
}

class DatabaseExporter implements Exporter {
    public void export(String data) {
        System.out.println("Saving data into Database:\n" + data);
    }
}

public class ExportMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Export Type:");
        System.out.println("1. PDF  2. CSV  3. Database");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter data to export: ");
        String data = sc.nextLine();

        Exporter exporter;

        switch (choice) {
            case 1: exporter = new PDFExporter(); break;
            case 2: exporter = new CSVExporter(); break;
            default: exporter = new DatabaseExporter();
        }

        exporter.export(data);
        sc.close();
    }
}
