import java.util.ArrayList;
import java.util.List;

public class Gangguan {
    private int id;
    private String kode;
    private String nama;
    private String deskripsi;
    private String saranPenanganan;
    private static List<Gangguan> daftarGangguan = new ArrayList<>();

    public Gangguan(int id, String kode, String nama, String deskripsi, String saranPenanganan) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.saranPenanganan = saranPenanganan;
    }

    public Gangguan create(Gangguan data) {
        daftarGangguan.add(data);
        return data;
    }

    public boolean update(Gangguan data) {
        boolean ada = delete(data.id);
        if (ada) daftarGangguan.add(data);
        return ada;
    }

    public boolean delete(int id) {
        return daftarGangguan.removeIf(gangguan -> gangguan.id == id);
    }

    public Gangguan getById(int id) {
        for (Gangguan gangguan : daftarGangguan) {
            if (gangguan.id == id) return gangguan;
        }
        return null;
    }

    public String getNama() {
        return nama;
    }

    public String getSaranPenanganan() {
        return saranPenanganan;
    }

    public List<Gangguan> getAll() {
        return daftarGangguan;
    }
}
