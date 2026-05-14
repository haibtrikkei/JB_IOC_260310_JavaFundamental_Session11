package bai_co_ban_1;

import java.util.Scanner;

public class Warrior extends Character{
    private float physicalDamage;
    private String weaponType;

    public Warrior() {
    }

    public Warrior(String characterName, Integer level, Float healthPoints, Float mamaPoints, float physicalDamage, String weaponType) {
        super(characterName, level, healthPoints, mamaPoints);
        this.physicalDamage = physicalDamage;
        this.weaponType = weaponType;
    }

    public float getPhysicalDamage() {
        return physicalDamage;
    }

    public void setPhysicalDamage(float physicalDamage) {
        this.physicalDamage = physicalDamage;
    }

    public String getWeaponType() {
        return weaponType;
    }

    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }

    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào sức mạnh vật lý: ");
        physicalDamage = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập vào loại vũ khí sử dụng: ");
        weaponType = sc.nextLine();
    }

    @Override
    public void display() {
        System.out.println("-----------------------");
        System.out.println("Chiến binh: ");
        super.display();
        System.out.println("Sức mạnh vật lý: "+physicalDamage);
        System.out.println("Loại vú khí sử dụng: "+weaponType);
    }
}
