import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class PersonalDiaryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DiaryManager manager = new DiaryManager();

        while (true) {
            System.out.println("\n--- Personal Diary App ---");
            System.out.println("1. Add Entry");
            System.out.println("2. View All Entries");
            System.out.println("3. Search Entry by Date (YYYY-MM-DD)");
            System.out.println("4. Delete Entry by Date (YYYY-MM-DD)");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    System.out.print("Enter content: ");
                    String content = sc.nextLine();
                    manager.addEntry(new DiaryEntry(date, content));
                    System.out.println("Entry added successfully!");
                    break;

                case 2:
                    List<DiaryEntry> entries = manager.getAllEntries();
                    for (DiaryEntry entry : entries) {
                        System.out.println(entry);
                    }
                    break;

                case 3:
                    System.out.print("Enter date to search (YYYY-MM-DD): ");
                    LocalDate searchDate = LocalDate.parse(sc.nextLine());
                    manager.searchEntriesByDate(searchDate);
                    break;

                case 4:
                    System.out.print("Enter date to delete (YYYY-MM-DD): ");
                    LocalDate deleteDate = LocalDate.parse(sc.nextLine());
                    manager.deleteEntry(deleteDate);
                    break;

                case 5:
                    System.out.println("Exiting Diary App. Bye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
