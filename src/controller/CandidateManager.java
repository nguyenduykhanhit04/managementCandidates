/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * CandidateManager.java, 10/08/2026
 */
package controller;

import dao.CandidateDAO;
import model.Candidate;
import model.Experience;
import model.Fresher;
import model.Intern;
import util.Validator;

import java.util.ArrayList;
import java.util.List;

/**
 * class dinh nghia lop CandidateManager dung de quan ly ung vien
 * @author khanh
 */
public class CandidateManager {
    private CandidateDAO candidateDAO = new CandidateDAO();

    /**
     * decription Ham tao moi ung vien va luu vao DB
     * @author khanh
     *
     * @param loaiUngVien loai ung vien (0: Experience, 1: Fresher, 2: Intern)
     */
    public void createCandidate(int loaiUngVien) {
        while (true) {
            System.out.println("Enter Candidate ID:");
            String maUngVien = Validator.checkInputString();

            System.out.println("Enter First Name:");
            String hoUngVien = Validator.checkInputString();

            System.out.println("Enter Last Name:");
            String tenUngVien = Validator.checkInputString();

            System.out.println("Enter Birth Date (YYYY):");
            int namSinh = Validator.checkInputBirthDate();

            System.out.println("Enter Address:");
            String diaChi = Validator.checkInputString();

            System.out.println("Enter Phone:");
            String soDienThoai = Validator.checkInputPhone();

            System.out.println("Enter Email:");
            String email = Validator.checkInputEmail();

            Candidate ungVien = null;

            if (loaiUngVien == 0) {
                System.out.println("Enter Year of Experience:");
                int namKinhNghiem = Validator.checkInputExpInYear();
                System.out.println("Enter Professional Skill:");
                String kyNang = Validator.checkInputString();
                ungVien = new Experience(maUngVien, hoUngVien, tenUngVien, namSinh, diaChi, soDienThoai, email, loaiUngVien, namKinhNghiem, kyNang);
            } else if (loaiUngVien == 1) {
                System.out.println("Enter Graduation Date (Year):");
                int namTotNghiep = Validator.checkInputIntLimit(1900, 2100);
                System.out.println("Enter Graduation Rank (Excellence, Good, Fair, Poor):");
                String xepLoai = Validator.checkInputGraduationRank();
                System.out.println("Enter Education (University):");
                String truongHoc = Validator.checkInputString();
                ungVien = new Fresher(maUngVien, hoUngVien, tenUngVien, namSinh, diaChi, soDienThoai, email, loaiUngVien, namTotNghiep, xepLoai, truongHoc);
            } else if (loaiUngVien == 2) {
                System.out.println("Enter Majors:");
                String chuyenNganh = Validator.checkInputString();
                System.out.println("Enter Semester:");
                int hocKy = Validator.checkInputIntLimit(1, 20);
                System.out.println("Enter University Name:");
                String tenTruong = Validator.checkInputString();
                ungVien = new Intern(maUngVien, hoUngVien, tenUngVien, namSinh, diaChi, soDienThoai, email, loaiUngVien, chuyenNganh, hocKy, tenTruong);
            }

            if (ungVien != null) {
                if (candidateDAO.insert(ungVien)) {
                    System.out.println("Candidate created and saved successfully.");
                } else {
                    System.err.println("Failed to save candidate to Database.");
                }
            }

            System.out.print("Do you want to continue (Y/N)? ");
            if (!Validator.checkInputYN()) {
                displayAllCandidates();
                break;
            }
        }
    }

    /**
     * decription Ham tim kiem ung vien
     * @author khanh
     */
    public void searchCandidate() {
        System.out.println("Enter Candidate name (First name or Last name):");
        String tenTimKiem = Validator.checkInputString();

        System.out.println("Enter type of candidate (0: Experience, 1: Fresher, 2: Intern):");
        int loaiTimKiem = Validator.checkInputIntLimit(0, 2);

        List<Candidate> danhSachTimThay = candidateDAO.search(tenTimKiem, loaiTimKiem);

        System.out.println("\nThe candidates found:");
        for (Candidate ungVien : danhSachTimThay) {
            System.out.println(ungVien.getFullName() + " | " + ungVien.getBirthDate() + " | " +
                    ungVien.getAddress() + " | " + ungVien.getPhone() + " | " + ungVien.getEmail() + " | " + ungVien.getCandidateType());
        }
    }

    /**
     * decription Ham hien thi tat ca ung vien
     * @author khanh
     */
    private void displayAllCandidates() {
        List<Candidate> danhSachUngVien = candidateDAO.findAll();
        System.out.println("List of all candidates:");
        for (Candidate ungVien : danhSachUngVien) {
            System.out.println(ungVien.getFullName() + " | " + ungVien.getCandidateType());
        }
    }
}
