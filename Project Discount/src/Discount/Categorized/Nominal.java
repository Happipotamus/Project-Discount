package Discount.Categorized;
import Discount.Frame;
/**
 *
 * @author Vortigern
 */
public class Nominal extends Frame {
    double nominalPotongan;

    public Nominal(String namaDiskon, double nominalPotongan) {
        super(namaDiskon);
        this.nominalPotongan = nominalPotongan;
    }

    @Override
    public double hitungPotongan(double totalBelanja) {
        return (nominalPotongan > totalBelanja) ? totalBelanja : nominalPotongan;
    }
}
