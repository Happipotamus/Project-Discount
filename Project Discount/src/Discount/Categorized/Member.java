package Discount.Categorized;
import Discount.Frame;
/**
 *
 * @author Vortigern
 */
public class Member extends Frame {
     double persen;

    public Member(String namaTier, double persen) {
        super("Member " + namaTier);
        this.persen = persen;
    }

//    public Member(double persen) {
//        super("Member Regular");
//        this.persen = persen;
//    }

    @Override
    public double hitungPotongan(double totalBelanja) {
        return totalBelanja * (persen / 100);
    }
}
