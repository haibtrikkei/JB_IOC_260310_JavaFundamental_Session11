package bai_nang_cao_1;

import java.util.Scanner;

public class MobaPlayer extends EsportsPlayer{
    private MainRoleValue mainRole;
    private float kdaRatio;

    public MobaPlayer() {
    }

    public MobaPlayer(String playerId, String playerName, String teamName, Double salary, MainRoleValue mainRole, float kdaRatio) {
        super(playerId, playerName, teamName, salary);
        this.mainRole = mainRole;
        this.kdaRatio = kdaRatio;
    }

    public MainRoleValue getMainRole() {
        return mainRole;
    }

    public void setMainRole(MainRoleValue mainRole) {
        this.mainRole = mainRole;
    }

    public float getKdaRatio() {
        return kdaRatio;
    }

    public void setKdaRatio(float kdaRatio) {
        this.kdaRatio = kdaRatio;
    }

    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào vị trí thi đấu (Top,Mid,Rừng): ");
        mainRole = MainRoleValue.valueOf(sc.nextLine());
        System.out.println("Nhập chỉ số KDA (Kill, Death, Assistant): ");
        kdaRatio = sc.nextFloat();
    }

    @Override
    public void display() {
        System.out.println("--------------------");
        System.out.println("Tuyển thủ game MOBA: ");
        super.display();
        System.out.println("Vị trí thi đấu: "+mainRole);
        System.out.println("Chỉ số KDA: "+kdaRatio);
    }
}
