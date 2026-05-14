package demo_interface;

public class Test {
    public static void main(String[] args) {
        KeThuaGiaoDien obj = new KeThuaGiaoDien();

        System.out.println("Gọi hàm cộng 2 tham số: "+obj.cong(10,20));
        System.out.println("Gọi hàm cộng 3 tham số: "+obj.cong(10,20,30));
    }
}
