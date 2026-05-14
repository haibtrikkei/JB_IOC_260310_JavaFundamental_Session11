package bai_co_ban_1;

import java.util.Scanner;

public class Character {
    private String characterName;
    private Integer level;
    private Float healthPoints;
    private Float mamaPoints;

    public Character() {
    }

    public Character(String characterName, Integer level, Float healthPoints, Float mamaPoints) {
        this.characterName = characterName;
        this.level = level;
        this.healthPoints = healthPoints;
        this.mamaPoints = mamaPoints;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Float getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(Float healthPoints) {
        this.healthPoints = healthPoints;
    }

    public Float getMamaPoints() {
        return mamaPoints;
    }

    public void setMamaPoints(Float mamaPoints) {
        this.mamaPoints = mamaPoints;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào tên nhân vật: ");
        characterName = sc.nextLine();
        System.out.println("Nhập cấp độ: ");
        level = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập lượng máu: ");
        healthPoints = sc.nextFloat();
        System.out.println("Nhập lượng năng lượng: ");
        mamaPoints = sc.nextFloat();
    }

    public void display(){
        System.out.println("Tên nhân vật: "+characterName);
        System.out.println("Cấp độ: "+level);
        System.out.println("Lượng máu: "+healthPoints);
        System.out.println("Lượng năng lượng: "+mamaPoints);
    }
}
