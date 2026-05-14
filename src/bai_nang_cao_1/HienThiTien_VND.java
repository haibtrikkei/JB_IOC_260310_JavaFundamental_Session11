package bai_nang_cao_1;

import java.text.NumberFormat;
import java.util.Locale;

public class HienThiTien_VND {
    public static void main(String[] args) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.of("vi","VN"));
        System.out.println("Lương cơ bản: "+nf.format(252632543));
    }
}
