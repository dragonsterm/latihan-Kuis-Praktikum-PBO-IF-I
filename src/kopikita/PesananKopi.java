/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author mahar
 */
public abstract class PesananKopi {
    private String namaKopi;
    private int hargaDasar;

    public PesananKopi(String namaKopi, int hargaDasar) throws DataPesananTidakValidException {
        if (hargaDasar <= 0 ) {
            throw new DataPesananTidakValidException("harga benilai 0 atau negative");
        }
        this.namaKopi = namaKopi;
        this.hargaDasar = hargaDasar;
    }
    
    public abstract int hitungTotalHarga();

    public String getNamaKopi() {
        return namaKopi;
    }

    public int getHargaDasar() {
        return hargaDasar;
    }
    
}
