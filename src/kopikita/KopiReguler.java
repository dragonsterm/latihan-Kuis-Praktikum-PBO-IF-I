/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author mahar
 */
public class KopiReguler extends PesananKopi {

    public KopiReguler(int hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Regular", hargaDasar);
    }

    @Override
    public int hitungTotalHarga() {
        return getHargaDasar();
    }
    
}
