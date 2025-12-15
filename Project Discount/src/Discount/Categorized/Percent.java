package Discount.Categorized;
import Discount.Frame;
/**
 *
 * @author Vortigern
 */
public class Percent extends Frame {
    double persentase;
    
    public Percent(String namaDiskon, double persentase) {
        super(namaDiskon); 
        this.persentase = persentase;
    }

    @Override
    public double hitungPotongan(double totalBelanja) {
        return totalBelanja * (persentase / 100);
    }
}
