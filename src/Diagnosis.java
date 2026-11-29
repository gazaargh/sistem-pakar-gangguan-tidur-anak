import java.util.ArrayList;
import java.util.List;

public class Diagnosis {
    private int id;
    private int userId;
    private int anakId;
    private int gangguanId;
    private String tanggal;
    private static List<Diagnosis> daftarDiagnosis = new ArrayList<>();

    public Diagnosis(int id, int userId, int anakId, int gangguanId, String tanggal) {
        this.id = id;
        this.userId = userId;
        this.anakId = anakId;
        this.gangguanId = gangguanId;
        this.tanggal = tanggal;
    }

    public Diagnosis simpanHasil(Diagnosis data) {
        daftarDiagnosis.add(data);
        return data;
    }

    public List<Diagnosis> getByUser(int idUser) {
        List<Diagnosis> hasil = new ArrayList<>();
        for (Diagnosis diagnosis : daftarDiagnosis) {
            if (diagnosis.userId == idUser) hasil.add(diagnosis);
        }
        return hasil;
    }

    public Diagnosis getById(int id) {
        for (Diagnosis diagnosis : daftarDiagnosis) {
            if (diagnosis.id == id) return diagnosis;
        }
        return null;
    }

    public List<Diagnosis> getAll(String filter) {
        List<Diagnosis> hasil = new ArrayList<>();
        for (Diagnosis diagnosis : daftarDiagnosis) {
            if (diagnosis.tanggal.contains(filter)) hasil.add(diagnosis);
        }
        return hasil;
    }
}
