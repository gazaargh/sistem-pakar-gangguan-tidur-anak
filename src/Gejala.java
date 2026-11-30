import java.util.ArrayList;
import java.util.List;

public class Gejala {
    private int id;
    private String kode;
    private String nama;
    private static List<Gejala> daftarGejala = new ArrayList<>();

    public Gejala(int id, String kode, String nama) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
    }

    public Gejala create(Gejala data) {
        daftarGejala.add(data);
        return data;
    }

    public boolean update(Gejala data) {
        boolean ada = delete(data.id);
        if (ada) daftarGejala.add(data);
        return ada;
    }

    public boolean delete(int id) {
        return daftarGejala.removeIf(gejala -> gejala.id == id);
    }

    public List<Gejala> getAll() {
        return daftarGejala;
    }
}
