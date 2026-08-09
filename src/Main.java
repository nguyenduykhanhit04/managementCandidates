/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Main.java, 10/08/2026
 */
import controller.CandidateManager;
import util.Validator;

/**
 * class dinh nghia lop Main chua ham chay chuong trinh
 * @author khanh
 */
public class Main {

    /**
     * decription Ham chinh de khoi dong ung dung
     * @author khanh
     *
     * @param args tham so dong lenh
     */
    public static void main(String[] args) {
        CandidateManager quanLy = new CandidateManager();
        while (true) {
            System.out.println("CANDIDATE MANAGEMENT SYSTEM");
            System.out.println("1. Experience");
            System.out.println("2. Fresher");
            System.out.println("3. Internship");
            System.out.println("4. Searching");
            System.out.println("5. Exit");
            System.out.println("Please choose an option:");

            int luaChon = Validator.checkInputIntLimit(1, 5);
            switch (luaChon) {
                case 1:
                    quanLy.createCandidate(0); // 0: Experience
                    break;
                case 2:
                    quanLy.createCandidate(1); // 1: Fresher
                    break;
                case 3:
                    quanLy.createCandidate(2); // 2: Intern
                    break;
                case 4:
                    quanLy.searchCandidate();
                    break;
                case 5:
                    System.out.println("Exiting the program...");
                    return;
            }
        }
    }
}