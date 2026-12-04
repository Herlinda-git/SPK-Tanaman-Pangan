import java.util.ArrayList;
import java.util.List;

public class Petani extends User {
    private List<Lahan> daftarLahan = new ArrayList<>();

    public Petani(int id_user, String nama, String email, String password) {
        super(id_user, nama, email, password, "Petani");
    }

    public void tambahLahan(Lahan lahan) {
        daftarLahan.add(lahan);
        System.out.println("Lahan '" + lahan.getNama() + "' ditambahkan oleh " + this.nama);
    }

    public List<Lahan> getDaftarLahan() {
        return daftarLahan;
    }

    public void lihatHasilRekomendasi(RekomendasiResult hasil) {
        hasil.tampilkanHasil();
    }
}
