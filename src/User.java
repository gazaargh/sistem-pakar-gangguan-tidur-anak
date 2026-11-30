import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String nama;
    private String username;
    private String password;
    private String role;
    private String createdAt;
    private static List<User> daftarUser = new ArrayList<>();

    public User(int id, String nama, String username, String password, String role, String createdAt) {
        this.id = id;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
    }

    public User simpanUser(User data) {
        daftarUser.add(data);
        return data;
    }

    public boolean cekUsernameEmail(String usernameEmail) {
        return getUser(usernameEmail) != null;
    }

    public boolean cekPassword(String password) {
        return this.password.equals(password);
    }

    public User getUser(String usernameEmail) {
        for (User user : daftarUser) {
            if (user.username.equals(usernameEmail)) return user;
        }
        return null;
    }
}
