package bai_nang_cao_1;

import java.util.Scanner;

public class ShooterPlayer extends EsportsPlayer{
    private float accuracyRate;
    private String preferredWeapon;

    public ShooterPlayer() {
    }

    public ShooterPlayer(String playerId, String playerName, String teamName, Double salary, float accuracyRate, String preferredWeapon) {
        super(playerId, playerName, teamName, salary);
        this.accuracyRate = accuracyRate;
        this.preferredWeapon = preferredWeapon;
    }

    public float getAccuracyRate() {
        return accuracyRate;
    }

    public void setAccuracyRate(float accuracyRate) {
        this.accuracyRate = accuracyRate;
    }

    public String getPreferredWeapon() {
        return preferredWeapon;
    }

    public void setPreferredWeapon(String preferredWeapon) {
        this.preferredWeapon = preferredWeapon;
    }

    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tỷ lệ bắn trúng: ");
        accuracyRate = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập vũ khí sở trường: ");
        preferredWeapon = sc.nextLine();
    }

    @Override
    public void display() {
        System.out.println("--------------------");
        System.out.println("Tuyển thủ bắn súng: ");
        super.display();
        System.out.println("Tỷ lệ bắn trúng: "+accuracyRate);
        System.out.println("Vũ khí sở trường: "+preferredWeapon);
    }
}
