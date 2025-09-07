import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class DiaryManager {
    private static final String FILE_NAME = "diary.txt";

    public void addEntry(DiaryEntry entry) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(entry.getDate() + "::" + entry.getContent());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing entry: " + e.getMessage());
        }
    }

    public List<DiaryEntry> getAllEntries() {
        List<DiaryEntry> entries = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("::");
                LocalDate date = LocalDate.parse(parts[0]);
                String content = parts[1];
                entries.add(new DiaryEntry(date, content));
            }
        } catch (IOException e) {
            System.out.println("Error reading entries: " + e.getMessage());
        }
        return entries;
    }

    public void searchEntriesByDate(LocalDate searchDate) {
        List<DiaryEntry> entries = getAllEntries();
        boolean found = false;
        for (DiaryEntry entry : entries) {
            if (entry.getDate().equals(searchDate)) {
                System.out.println(entry);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No entry found for date: " + searchDate);
        }
    }

    public void deleteEntry(LocalDate dateToDelete) {
        List<DiaryEntry> entries = getAllEntries();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            boolean deleted = false;
            for (DiaryEntry entry : entries) {
                if (!entry.getDate().equals(dateToDelete)) {
                    writer.write(entry.getDate() + "::" + entry.getContent());
                    writer.newLine();
                } else {
                    deleted = true;
                }
            }
            if (deleted) {
                System.out.println("Entry deleted successfully.");
            } else {
                System.out.println("No entry found for date: " + dateToDelete);
            }
        } catch (IOException e) {
            System.out.println("Error deleting entry: " + e.getMessage());
        }
    }
}
