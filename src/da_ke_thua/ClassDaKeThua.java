package da_ke_thua;

public class ClassDaKeThua extends ClassCommon1 implements InterfaceB,InterfaceA,InterfaceC{
    @Override
    public int cong(int a, int b) {
        return a+b;
    }

    @Override
    public int cong(int a, int b, int c) {
        return a+b+c;
    }

    public void goiHamNhan(){
        System.out.println("Tích 2 số: ");
    }

    @Override
    public float device(int a, int b) {
        return 0;
    }
}
