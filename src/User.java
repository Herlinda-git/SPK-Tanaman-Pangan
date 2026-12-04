package src;
public  class User {
    protected int id_user;
    protected String nama;
    protected String email;
    protected String password;
    protected String peran;

    public User(int id_user, String nama, String email, String password, String peran) {
        this.id_user = id_user;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.peran = peran;
    }

    public boolean register() {
        System.out.println("Akun " + nama + " (" + peran + ") berhasil didaftarkan.");
        return true;
    }

    public boolean login(String email, String password) {
        return this.email != null && this.email.equals(email) 
            && this.password != null && this.password.equals(password);
    }

    public String getNama() { return nama; }
    public int getIdUser() { return id_user; }
}
