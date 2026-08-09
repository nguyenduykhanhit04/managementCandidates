/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * CandidateDAO.java, 10/08/2026
 */
package dao;

import model.Candidate;
import model.Experience;
import model.Fresher;
import model.Intern;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * class dinh nghia lop CandidateDAO dung de thao tac voi co so du lieu ung vien
 * @author khanh
 */
public class CandidateDAO {
    
    /**
     * decription Ham them ung vien vao co so du lieu
     * @author khanh
     *
     * @param ungVien ung vien can them
     * @return true neu them thanh cong, false neu that bai
     */
    public boolean insert(Candidate ungVien) {
        String cauLenhSql = "INSERT INTO candidate (candidate_id, first_name, last_name, birth_date, address, phone, email, candidate_type, exp_in_year, pro_skill, graduation_date, graduation_rank, education, majors, semester, university_name) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection ketNoi = DBConnection.getConnection();
             PreparedStatement cauLenh = ketNoi.prepareStatement(cauLenhSql)) {

            if (ketNoi == null) return false;

            cauLenh.setString(1, ungVien.getCandidateId());
            cauLenh.setString(2, ungVien.getFirstName());
            cauLenh.setString(3, ungVien.getLastName());
            cauLenh.setInt(4, ungVien.getBirthDate());
            cauLenh.setString(5, ungVien.getAddress());
            cauLenh.setString(6, ungVien.getPhone());
            cauLenh.setString(7, ungVien.getEmail());
            cauLenh.setInt(8, ungVien.getCandidateType());

            // Mac dinh cac thuoc tinh rieng la null
            cauLenh.setObject(9, null);
            cauLenh.setString(10, null);
            cauLenh.setObject(11, null);
            cauLenh.setString(12, null);
            cauLenh.setString(13, null);
            cauLenh.setString(14, null);
            cauLenh.setObject(15, null);
            cauLenh.setString(16, null);

            if (ungVien instanceof Experience) {
                Experience ungVienExp = (Experience) ungVien;
                cauLenh.setInt(9, ungVienExp.getExpInYear());
                cauLenh.setString(10, ungVienExp.getProfessionalSkill());
            } else if (ungVien instanceof Fresher) {
                Fresher ungVienFresher = (Fresher) ungVien;
                cauLenh.setInt(11, ungVienFresher.getGraduationDate());
                cauLenh.setString(12, ungVienFresher.getGraduationRank());
                cauLenh.setString(13, ungVienFresher.getEducation());
            } else if (ungVien instanceof Intern) {
                Intern ungVienIntern = (Intern) ungVien;
                cauLenh.setString(14, ungVienIntern.getMajors());
                cauLenh.setInt(15, ungVienIntern.getSemester());
                cauLenh.setString(16, ungVienIntern.getUniversityName());
            }

            return cauLenh.executeUpdate() > 0;
        } catch (SQLException loi) {
            loi.printStackTrace();
        }
        return false;
    }

    /**
     * decription Ham lay tat ca ung vien
     * @author khanh
     *
     * @return danh sach ung vien
     */
    public List<Candidate> findAll() {
        List<Candidate> danhSachUngVien = new ArrayList<>();
        String cauLenhSql = "SELECT * FROM candidate";
        try (Connection ketNoi = DBConnection.getConnection();
             PreparedStatement cauLenh = ketNoi.prepareStatement(cauLenhSql);
             ResultSet ketQua = cauLenh.executeQuery()) {

            if (ketNoi == null) return danhSachUngVien;

            while (ketQua.next()) {
                danhSachUngVien.add(mapRow(ketQua));
            }
        } catch (SQLException loi) {
            loi.printStackTrace();
        }
        return danhSachUngVien;
    }

    /**
     * decription Ham tim kiem ung vien
     * @author khanh
     *
     * @param ten ten ung vien (first name hoac last name)
     * @param loaiUngVien loai ung vien (0, 1, 2)
     * @return danh sach ung vien tim thay
     */
    public List<Candidate> search(String ten, int loaiUngVien) {
        List<Candidate> danhSachUngVien = new ArrayList<>();
        String cauLenhSql = "SELECT * FROM candidate WHERE candidate_type = ? AND (first_name LIKE ? OR last_name LIKE ?)";
        try (Connection ketNoi = DBConnection.getConnection();
             PreparedStatement cauLenh = ketNoi.prepareStatement(cauLenhSql)) {
            
            if (ketNoi == null) return danhSachUngVien;

            cauLenh.setInt(1, loaiUngVien);
            String chuoiTimKiem = "%" + ten + "%";
            cauLenh.setString(2, chuoiTimKiem);
            cauLenh.setString(3, chuoiTimKiem);

            try (ResultSet ketQua = cauLenh.executeQuery()) {
                while (ketQua.next()) {
                    danhSachUngVien.add(mapRow(ketQua));
                }
            }
        } catch (SQLException loi) {
            loi.printStackTrace();
        }
        return danhSachUngVien;
    }

    /**
     * decription Ham anh xa du lieu tu ResultSet thanh doi tuong Candidate
     * @author khanh
     *
     * @param ketQua ban ghi ket qua truy van
     * @return doi tuong ung vien
     * @throws SQLException neu co loi khi doc du lieu
     */
    private Candidate mapRow(ResultSet ketQua) throws SQLException {
        String id = ketQua.getString("candidate_id");
        String ho = ketQua.getString("first_name");
        String ten = ketQua.getString("last_name");
        int namSinh = ketQua.getInt("birth_date");
        String diaChi = ketQua.getString("address");
        String soDienThoai = ketQua.getString("phone");
        String email = ketQua.getString("email");
        int loaiUngVien = ketQua.getInt("candidate_type");

        switch (loaiUngVien) {
            case 0:
                int namKinhNghiem = ketQua.getInt("exp_in_year");
                String kyNang = ketQua.getString("pro_skill");
                return new Experience(id, ho, ten, namSinh, diaChi, soDienThoai, email, loaiUngVien, namKinhNghiem, kyNang);
            case 1:
                int namTotNghiep = ketQua.getInt("graduation_date");
                String xepLoai = ketQua.getString("graduation_rank");
                String truongHoc = ketQua.getString("education");
                return new Fresher(id, ho, ten, namSinh, diaChi, soDienThoai, email, loaiUngVien, namTotNghiep, xepLoai, truongHoc);
            case 2:
                String chuyenNganh = ketQua.getString("majors");
                int hocKy = ketQua.getInt("semester");
                String tenTruong = ketQua.getString("university_name");
                return new Intern(id, ho, ten, namSinh, diaChi, soDienThoai, email, loaiUngVien, chuyenNganh, hocKy, tenTruong);
            default:
                return null;
        }
    }
}
