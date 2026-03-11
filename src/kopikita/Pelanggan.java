/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author mahar
 */
public class Pelanggan {
    private static int counter = 0;
    private String idPelanggan;
    private String nama;
    private String nomorMeja;

    public Pelanggan(String nama, String nomorMeja) {
        counter++;
        this.idPelanggan = String.format("C%03d", counter);
        this.nama = nama;
        this.nomorMeja = nomorMeja;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorMeja() {
        return nomorMeja;
    }
    
    
}
