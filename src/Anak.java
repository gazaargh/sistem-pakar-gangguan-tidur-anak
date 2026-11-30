import java.util.ArrayList;
import java.util.List;

public class Anak {
    private int id;
    private int userId;
    private String nama;
    private int usia;
    private String jenisKelamin;
    private String createdAt;
    private static List<Anak> daftarAnak = new ArrayList<>();

    public Anak(int id, int userId, String nama, int usia, String jenisKelamin, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.nama = nama;
        this.usia = usia;
        this.jenisKelamin = jenisKelamin;
        this.createdAt = createdAt;
    }

    public Anak createAnak(Anak data) {
        daftarAnak.add(data);
        return data;
    }
}
