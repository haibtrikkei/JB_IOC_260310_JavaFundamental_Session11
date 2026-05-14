package bai_co_ban_1;

public class Main {
    public static void main(String[] args) {
        Warrior w1;
        Mage m1;

        w1 = new Warrior();
        m1 = new Mage();

        w1.input();
        m1.input();

        w1.display();
        m1.display();
    }
}
