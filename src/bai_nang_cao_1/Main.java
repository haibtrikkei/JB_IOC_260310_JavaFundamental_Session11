package bai_nang_cao_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);

        do{
            System.out.println("Nhập số lượng tuyển thủ: ");
            n = Integer.parseInt(sc.nextLine());
            if(n<1){
                System.out.println("Phải nhập số lượng tuyển thủ >0");
            }
        }while(n<1);

        EsportsPlayer[] list = new EsportsPlayer[n];

        int awnserValue;
        for(int i=0;i<n;i++){
            boolean flag = true;
            while(flag){
                System.out.println("Bạn muốn nhập tuyển thủ bắn súng (ShootPlayer) - 1 hay tuyển thủ game Moba - 2: ");
                awnserValue = Integer.parseInt(sc.nextLine());
                switch (awnserValue){
                    case 1:
                        ShooterPlayer sp = new ShooterPlayer();
                        sp.input();
                        list[i] = sp;
                        flag = false;
                        break;
                    case  2:
                        MobaPlayer mp = new MobaPlayer();
                        mp.input();
                        list[i] = mp;
                        flag = false;
                        break;
                    default:
                        System.out.println("Bạn phải nhập vào 1 hoặc 2");
                }
            }
        }

        System.out.println("\nThông tin các tuyển thủ: ");
        for(EsportsPlayer ep : list){
            ep.display();
        }
    }
}
