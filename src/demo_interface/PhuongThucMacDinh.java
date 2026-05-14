package demo_interface;

public interface PhuongThucMacDinh {
    int cong(int a, int b);

    default int cong(int a, int b, int c){
        return a+b+c;
    }

    static final int n = 1000;
}
