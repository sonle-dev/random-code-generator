package practice;

import java.util.Random;
import java.util.Scanner;

public class RandomCodeGenerator {

    private static final String ALPHA_NUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập độ dài chuỗi ngẫu nhiên n (1 <= n <= 1000): ");
        int n = scanner.nextInt();

        if (n < 1 || n > 1000) {
            System.out.println("Độ dài nhập vào không hợp lệ. Vui lòng nhập n trong khoảng [1, 1000].");
        } else {
            String randomCode = generateRandomString(n);
            System.out.println("Chuỗi ngẫu nhiên tạo ra là: \"" + randomCode + "\"");
        }

        scanner.close();
    }

    public static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(ALPHA_NUMERIC.length());
            char randomChar = ALPHA_NUMERIC.charAt(randomIndex);
            sb.append(randomChar);
        }

        return sb.toString();
    }
}