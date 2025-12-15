package Discount.Categorized;
import Discount.Frame;
/**
 *
 * @author Vortigern
 */
public class Bulk extends Frame {
    double batasMinimal;
    double persenDiskon;

    public Bulk(double batasMinimal, double persenDiskon) {
        super("Diskon Borong > " + (int)batasMinimal);
        this.batasMinimal = batasMinimal;
        this.persenDiskon = persenDiskon;
    }

    @Override
    public double hitungPotongan(double totalBelanja) {
        if (totalBelanja >= batasMinimal) {
            return totalBelanja * (persenDiskon / 100);
        }
        return 0;
    }
}
