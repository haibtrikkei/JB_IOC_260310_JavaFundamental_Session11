package bai_nang_cao_1;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class EsportsPlayer {
    private String playerId;
    private String playerName;
    private String teamName;
    private Double salary;

    public EsportsPlayer() {
    }

    public EsportsPlayer(String playerId, String playerName, String teamName, Double salary) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.teamName = teamName;
        this.salary = salary;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
    public void input(){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Nhập mã cầu thủ: ");
        playerId = sc.nextLine();
        System.out.println("Nhập tên cầu thủ: ");
        playerName = sc.nextLine();
        System.out.println("Nhập tên đội: ");
        teamName = sc.nextLine();
        System.out.println("Nhập lương cơ bản: ");
        salary = sc.nextDouble();
    }

    public void display(){
        System.out.println("Mã cầu thủ: "+playerId);
        System.out.println("Tên cầu thủ: "+playerName);
        System.out.println("Tên đội: "+teamName);
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.of("vi","VN"));
        System.out.println("Lương cơ bản: "+nf.format(salary));
    }
}
