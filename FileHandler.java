import java.io.*;

// ABSTRACTION
// Logic for saving files
public class FileHandler {
    private static final String FILE_NAME = "sales_history.txt";

    public static void saveTransaction(String receipt) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            out.println("--- New Transaction ---");
            out.println(receipt);
            out.println("-----------------------\n");
        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }
    }
}