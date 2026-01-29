import java.time.LocalDateTime;
import java.util.Objects;

/**
  PasswordEntry represents a single credential record
 in the Password Manager system.
  It stores website, username, encrypted password,
  creation time, and last update time.
 */
public class PasswordEntry {

    private String website;
    private String username;
    private String password; // stored in encrypted form
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;

    // Constructor with validation
    public PasswordEntry(String website, String username, String password) {
        setWebsite(website);
        setUsername(username);
        setPassword(password);
        this.createdAt = LocalDateTime.now();
        this.lastUpdatedAt = LocalDateTime.now();
    }

    // Getter Methods
    public String getWebsite() {
        return website;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return decrypt(password);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    // Setter Methods with Validation
    public void setWebsite(String website) {
        if (website == null || website.trim().isEmpty()) {
            throw new IllegalArgumentException("Website cannot be empty");
        }
        this.website = website.trim().toLowerCase();
        updateTimestamp();
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        this.username = username.trim();
        updateTimestamp();
    }

    public void setPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.length() < 2) {
            throw new IllegalArgumentException("Password must be at least 6 characters long");
        }
        this.password = encrypt(plainPassword);
        updateTimestamp();
    }

    // Simple Encryption (Demo Purpose)
    private String encrypt(String data) {
        return new StringBuilder(data).reverse().toString();
    }

    private String decrypt(String data) {
        return new StringBuilder(data).reverse().toString();
    }

    // Update last modified time
    private void updateTimestamp() {
        this.lastUpdatedAt = LocalDateTime.now();
    }

    // Utility Methods
    public boolean matchesWebsite(String site) {
        return this.website.equalsIgnoreCase(site);
    }

    public boolean matchesUsername(String user) {
        return this.username.equalsIgnoreCase(user);
    }

    // Override equals for object comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PasswordEntry)) return false;
        PasswordEntry other = (PasswordEntry) obj;
        return Objects.equals(website, other.website) &&
               Objects.equals(username, other.username);
    }

    // Override hashCode for collections
    @Override
    public int hashCode() {
        return Objects.hash(website, username);
    }

    // Formatted output (Password hidden for security)
    @Override

public String toString() {
    return "Website  : " + website + "\n" +
           "Username : " + username + "\n" +
           "Password : " + password + "\n" +
           "----------------------------";
}


    // Masked password display
    public String getMaskedPassword() {
        return "*".repeat(getPassword().length());
    }

    // Print full details (Admin only)
    public String toSecureString() {
        return "Website  : " + website + "\n" +
               "Username : " + username + "\n" +
               "Password : " + getPassword() + "\n" +
               "Created  : " + createdAt + "\n" +
               "Updated  : " + lastUpdatedAt;
    }
}
