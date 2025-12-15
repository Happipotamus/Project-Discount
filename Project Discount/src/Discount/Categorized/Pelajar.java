package Discount.Categorized;
import Discount.Frame;
/**
 *
 * @author Vortigern
 */
public class Pelajar extends Frame {
    
    public Pelajar() {
        super("Diskon Pelajar (Fixed 10%)");
    }

    @Override
    public double hitungPotongan(double totalBelanja) {
        return totalBelanja * 0.10; // Selalu 10%
    }
}
