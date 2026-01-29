import java.util.*;
import java.io.*;

/**
 * Service layer for managing password entries.
 * Handles CRUD operations and file persistence.
 */
public class PasswordService {

    private List<PasswordEntry> list = new ArrayList<>();
    private final String FILE = "passwords.db";
    private final String BACKUP_FILE = "passwords_backup.db";

    // Add new entry
    public void addEntry(PasswordEntry p) {
        if (p == null) {
            throw new IllegalArgumentException("Password entry cannot be null");
        }
        list.add(p);
    }

    // Get all entries
    public List<PasswordEntry> getAll() {
        return Collections.unmodifiableList(list);
    }

    // Search by website
    public PasswordEntry search(String site) {
        for (PasswordEntry p : list) {
            if (p.getWebsite().equalsIgnoreCase(site)) {
                return p;
            }
        }
        return null;
    }

    // Update existing entry
    public boolean update(String website, String newUsername, String newPassword) {
        PasswordEntry entry = search(website);
        if (entry != null) {
            entry.setUsername(newUsername);
            entry.setPassword(newPassword);
            return true;
        }
        return false;
    }

    // Delete entry
    public boolean delete(String website) {
        Iterator<PasswordEntry> it = list.iterator();
        while (it.hasNext()) {
            PasswordEntry p = it.next();
            if (p.getWebsite().equalsIgnoreCase(website)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Get total number of stored passwords
    public int count() {
        return list.size();
    }

    // Save to file
    public void save() throws Exception {
        createBackup();
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (PasswordEntry p : list) {
                pw.println(p.getWebsite() + "," + p.getUsername() + "," + p.getPassword());
            }
        }
    }

    // Load from file
    public void load() throws Exception {
        File f = new File(FILE);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.split(",");
                list.add(new PasswordEntry(arr[0], arr[1], arr[2]));
            }
        }
    }

    // Create backup before saving
    private void createBackup() throws IOException {
        File original = new File(FILE);
        if (!original.exists()) return;

        try (InputStream in = new FileInputStream(original);
             OutputStream out = new FileOutputStream(BACKUP_FILE)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }
}
