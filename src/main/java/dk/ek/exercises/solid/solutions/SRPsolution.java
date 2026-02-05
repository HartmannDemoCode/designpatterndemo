package dk.ek.exercises.solid.solutions;

import dk.ek.exercises.solid.SRP;
import org.w3c.dom.DOMConfiguration;
import org.w3c.dom.ls.LSOutput;

import java.awt.*;

public class SRPsolution {
    public static void main(String[] args) {
        Document report = new Report();
        String text = report.getText();
        new ReportSaver().save(report, "/my/drive/somewhere");
        new Printer().print(report);

    }

    /**
     * Refactor so that:
     * Report handles only the data.
     * File saving and printing are handled by separate classes.
     */
    private static interface Document{
        String getText();
    }
    private static class ReportSaver{
        public void save(Document document, String location){
            System.out.println("Now saving file to: "+location);
        }
    }
    private static class Printer{
        public void print(Document document){
            System.out.println(document.getText());
        }
    }
    private static class Report implements Document{
        public String getText() {
            return "Annual financial report";
        }

//        public void saveToFile(String filename) {
//            // writes text to file
//        }
//
//        public void print() {
//            // prints report
//        }
    }

}
