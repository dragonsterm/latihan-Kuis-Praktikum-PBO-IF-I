/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author mahar
 */
public class KopiSpecial extends PesananKopi implements Refill {

    public KopiSpecial(int hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Spesial", hargaDasar);
    }

    @Override
    public int hitungTotalHarga() {
        return getHargaDasar() + 10000;
    }

    @Override
    public void cetakInfoRefill() {
        System.out.print("Refill: ");
        System.out.println("Gratis Refill Sekali KopiKita");
    }
    
}
