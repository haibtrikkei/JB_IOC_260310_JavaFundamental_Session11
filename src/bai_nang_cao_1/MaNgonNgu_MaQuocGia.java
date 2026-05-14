package bai_nang_cao_1;

import java.util.Locale;
import java.util.stream.Stream;

public class MaNgonNgu_MaQuocGia {
    public static void main(String[] args) {
        Locale[] arr = Locale.getAvailableLocales();
        for(Locale loc : arr){
            System.out.println(loc.getDisplayCountry()+":"+loc.getLanguage()+"_"+loc.getCountry());
        }
    }
}
