package b5;

import java.util.Scanner;

public class ConsoleView {
    Scanner sc = new Scanner(System.in);
    BenhNhanController controller = new BenhNhanController();
    BedService bedService = new BedService();

    public void start() {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem giường trống");
            System.out.println("2. Tiếp nhận bệnh nhân");
            System.out.println("0. Thoát");

            int choice = inputInt("Chọn: ");

            switch (choice) {
                case 1:
                    bedService.showEmptyBeds();
                    break;
                case 2:
                    handleTiepNhan();
                    break;
                case 0:
                    System.out.println("Thoát...");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
    private void handleTiepNhan() {
        String name = inputString("Tên: ");
        int age = inputInt("Tuổi: ");
        int bedId = inputInt("Mã giường: ");
        double amount = inputDouble("Tiền tạm ứng: ");

        controller.tiepNhan(name, age, bedId, amount);
    }
    private int inputInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập số!");
            }
        }
    }
    private double inputDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập số!");
            }
        }
    }
    private String inputString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}