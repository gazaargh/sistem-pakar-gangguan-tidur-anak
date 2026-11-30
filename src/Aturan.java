import java.util.ArrayList;
import java.util.List;

public class Aturan {
    private int id;
    private String kode;
    private int gangguanId;
    private List<Gejala> syarat = new ArrayList<>();
    private static List<Aturan> daftarAturan = new ArrayList<>();

    public Aturan(int id, String kode, int gangguanId) {
        this.id = id;
        this.kode = kode;
        this.gangguanId = gangguanId;
    }

    public void tambahGejala(Gejala gejala) {
        syarat.add(gejala);
    }

    public int prosesDiagnosis(List<Gejala> dipilih) {
        for (Aturan aturan : daftarAturan) {
            if (!aturan.syarat.isEmpty() && dipilih.containsAll(aturan.syarat)) {
                return aturan.gangguanId;
            }
        }
        return 0;
    }

    public Aturan create(Aturan data) {
        daftarAturan.add(data);
        return data;
    }

    public boolean update(Aturan data) {
        boolean ada = delete(data.id);
        if (ada) daftarAturan.add(data);
        return ada;
    }

    public boolean delete(int id) {
        return daftarAturan.removeIf(aturan -> aturan.id == id);
    }

    public List<Aturan> getAll() {
        return daftarAturan;
    }
}
