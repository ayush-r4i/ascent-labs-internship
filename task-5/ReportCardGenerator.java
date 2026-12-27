import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ReportCardGenerator {

    private static final int SUBJECTS = 3;

    public static void main(String[] args) {
        Path input = Path.of("students.txt");
        Path output = Path.of("report.txt");

        List<String> lines;
        try {
            lines = Files.readAllLines(input);
        } catch (NoSuchFileException e) {
            System.out.println("Error: file not found: " + input.toAbsolutePath());
            return;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        List<String> report = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        report.add(String.format("%-10s %10s  %s", "Name", "Percentage", "Grade"));

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) continue;

            try {
                report.add(processLine(line));
            } catch (IllegalArgumentException e) {
                errors.add("Line " + (i + 1) + ": " + e.getMessage());
            }
        }

        if (!errors.isEmpty()) {
            report.add("");
            report.add("Skipped records:");
            report.addAll(errors);
        }

        try {
            Files.write(output, report);
            System.out.println("Report written to " + output);
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }

    private static String processLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != SUBJECTS + 1) {
            throw new IllegalArgumentException("expected a name and " + SUBJECTS + " marks");
        }

        String name = parts[0].trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("name is missing");
        }

        double total = 0;
        for (int i = 1; i < parts.length; i++) {
            total += parseMark(parts[i].trim(), name);
        }

        double percentage = total / SUBJECTS;
        return String.format("%-10s %9.2f%%  %s", name, percentage, grade(percentage));
    }

    private static double parseMark(String text, String name) {
        double mark;
        try {
            mark = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("invalid mark '" + text + "' for " + name);
        }
        // written this way so that "NaN" is rejected too
        if (!(mark >= 0 && mark <= 100)) {
            throw new IllegalArgumentException("mark out of range '" + text + "' for " + name);
        }
        return mark;
    }

    private static String grade(double p) {
        if (p >= 90) return "A+";
        if (p >= 80) return "A";
        if (p >= 70) return "B";
        if (p >= 60) return "C";
        if (p >= 40) return "D";
        return "F";
    }
}