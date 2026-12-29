package src;

import java.util.List;

public class Admin extends User {

    public Admin(int id_user, String nama, String email, String password) {
        super(id_user, nama, email, password, "Admin");
    }

    public void kelolaUser(String aksi, User target) {
        System.out.println("[Admin] Melakukan " + aksi + " pada user: " + target.getNama());
    }

    public void kelolaTanaman(List<Tanaman> listTanaman, Tanaman tanamanBaru) {
        listTanaman.add(tanamanBaru);
        System.out.println("[Admin] Menambahkan data tanaman: " + tanamanBaru.getNama());
    }

    public void kelolaDataLatih(List<DataLatih> dataset, DataLatih dataBaru) {
        dataset.add(dataBaru);
    }

    public void latihModel(ModelNaiveBayes model, List<DataLatih> dataset) {
        System.out.println("[Admin] Memulai pelatihan model Naive Bayes...");
        boolean sukses = model.latihModel(dataset);
        if (sukses) {
            System.out.println("[Admin] Pelatihan model berhasil.");
        } else {
            System.out.println("[Admin] Pelatihan model gagal: data latih tidak memadai.");
        }
    }
}
