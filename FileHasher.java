import java.io.*;
import java.security.MessageDigest;

public class FileHasher {

    // Convert byte array to hex string
    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    // Function to compute SHA-256 hash of a file
    public static String getFileHash(String filePath) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        try (FileInputStream fis = new FileInputStream(filePath)) {
            byte[] byteArray = new byte[1024];
            int bytesCount;

            while ((bytesCount = fis.read(byteArray)) != -1) {
                digest.update(byteArray, 0, bytesCount);
            }
        }

        return bytesToHex(digest.digest());
    }

    // Save baseline hash into a file
    public static void saveBaseline(String hash) throws Exception {
        try (FileWriter writer = new FileWriter("baseline.txt")) {
            writer.write(hash);
        }
    }

    // Read baseline from file
    public static String readBaseline() throws Exception {
        File file = new File("baseline.txt");
        if (!file.exists()) return null;

        BufferedReader br = new BufferedReader(new FileReader(file));
        return br.readLine();
    }
    // --- MAIN ---
    public static void main(String[] args) {
        String fileToMonitor = "FileHasher.java"; // monitor this file itself

        try {
            String currentHash = getFileHash(fileToMonitor);
            String oldHash = readBaseline();

            // First run → No baseline exists
            if (oldHash == null) {
                System.out.println("No baseline found. Creating one...");
                saveBaseline(currentHash);
                System.out.println("Baseline saved: " + currentHash);
                return;
            }

            // Compare hashes
            System.out.println("Old Hash: " + oldHash);
            System.out.println("New Hash: " + currentHash);

            if (oldHash.equals(currentHash)) {
                System.out.println("\nSTATUS: ✔ File is INTACT (No changes detected)");
            } else {
                System.out.println("\nSTATUS: ✖ File has been MODIFIED!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
