package bai_co_ban_1;

import java.util.Scanner;

public class Mage extends Character{
    private Float magicDamage;
    private String magicType;

    public Mage() {
    }

    public Mage(String characterName, Integer level, Float healthPoints, Float mamaPoints, Float magicDamage, String magicType) {
        super(characterName, level, healthPoints, mamaPoints);
        this.magicDamage = magicDamage;
        this.magicType = magicType;
    }

    public Float getMagicDamage() {
        return magicDamage;
    }

    public void setMagicDamage(Float magicDamage) {
        this.magicDamage = magicDamage;
    }

    public String getMagicType() {
        return magicType;
    }

    public void setMagicType(String magicType) {
        this.magicType = magicType;
    }

    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập sức mạnh phép thuật: ");
        magicDamage = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập vào kiểu phép thuật: ");
        magicType = sc.nextLine();
    }

    @Override
    public void display() {
        System.out.println("--------------------");
        System.out.println("Phù thủy: ");
        super.display();
        System.out.println("Sức mạnh phép thuật: "+magicDamage);
        System.out.println("Kiểu phép thuật: "+magicType);
    }
}
