/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Validator.java, 10/08/2026
 */
package util;

import java.time.Year;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * class dinh nghia lop Validator chua cac ham kiem tra du lieu dau vao
 * @author khanh
 */
public class Validator {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    /**
     * decription Ham kiem tra so nguyen trong khoang cho phep
     * @author khanh
     *
     * @param min gia tri nho nhat
     * @param max gia tri lon nhat
     * @return so nguyen hop le
     */
    public static int checkInputIntLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(scanner.nextLine().trim());
                if (result < min || result > max) {
                    System.err.println("Vui long nhap so trong khoang [" + min + ", " + max + "]");
                    System.out.print("Nhap lai: ");
                    continue;
                }
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Vui long nhap so nguyen");
                System.out.print("Nhap lai: ");
            }
        }
    }

    /**
     * decription Ham kiem tra chuoi khong duoc de trong
     * @author khanh
     *
     * @return chuoi hop le
     */
    public static String checkInputString() {
        while (true) {
            String result = scanner.nextLine().trim();
            if (result.isEmpty()) {
                System.err.println("Khong duoc de trong");
                System.out.print("Nhap lai: ");
            } else {
                return result;
            }
        }
    }

    /**
     * decription Ham kiem tra lua chon Yes/No
     * @author khanh
     *
     * @return true neu Yes, false neu No
     */
    public static boolean checkInputYN() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("Y")) {
                return true;
            }
            if (result.equalsIgnoreCase("N")) {
                return false;
            }
            System.err.println("Vui long nhap y/Y hoac n/N.");
            System.out.print("Nhap lai: ");
        }
    }

    /**
     * decription Ham kiem tra so dien thoai phai co it nhat 10 so
     * @author khanh
     *
     * @return so dien thoai hop le
     */
    public static String checkInputPhone() {
        while (true) {
            String result = checkInputString();
            if (result.matches("^\\d{10,}$")) {
                return result;
            } else {
                System.err.println("So dien thoai phai la so va co it nhat 10 ky tu");
                System.out.print("Nhap lai: ");
            }
        }
    }

    /**
     * decription Ham kiem tra dinh dang email
     * @author khanh
     *
     * @return email hop le
     */
    public static String checkInputEmail() {
        while (true) {
            String result = checkInputString();
            if (Pattern.compile(EMAIL_REGEX).matcher(result).matches()) {
                return result;
            } else {
                System.err.println("Email phai dung dinh dang <account name>@<domain>");
                System.out.print("Nhap lai: ");
            }
        }
    }

    /**
     * decription Ham kiem tra so nam kinh nghiem
     * @author khanh
     *
     * @return so nam kinh nghiem tu 0 den 100
     */
    public static int checkInputExpInYear() {
        return checkInputIntLimit(0, 100);
    }

    /**
     * decription Ham kiem tra xep loai tot nghiep
     * @author khanh
     *
     * @return xep loai hop le
     */
    public static String checkInputGraduationRank() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("Excellence") ||
                    result.equalsIgnoreCase("Good") ||
                    result.equalsIgnoreCase("Fair") ||
                    result.equalsIgnoreCase("Poor")) {
                return result;
            } else {
                System.err.println("Vui long nhap 1 trong: Excellence, Good, Fair, Poor");
                System.out.print("Nhap lai: ");
            }
        }
    }

    /**
     * decription Ham kiem tra nam sinh hop le
     * @author khanh
     *
     * @return nam sinh hop le
     */
    public static int checkInputBirthDate() {
        int currentYear = Year.now().getValue();
        return checkInputIntLimit(1900, currentYear);
    }
}
