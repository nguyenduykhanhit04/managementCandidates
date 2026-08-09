/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Intern.java, 10/08/2026
 */
package model;

/**
 * class dinh nghia lop Intern ke thua tu Candidate
 * @author khanh
 */
public class Intern extends Candidate{

    private String majors;
    private int semester;
    private String universityName;

    /**
     * decription Ham khoi tao cho Intern
     * @author khanh
     *
     * @param candidateId ma ung vien
     * @param firstName ho ung vien
     * @param lastName ten ung vien
     * @param birthDate nam sinh
     * @param address dia chi
     * @param phone so dien thoai
     * @param email dia chi email
     * @param candidateType loai ung vien
     * @param majors chuyen nganh
     * @param semester hoc ky
     * @param universityName ten truong dai hoc
     */
    public Intern(String candidateId,
                  String firstName,
                  String lastName,
                  int birthDate,
                  String address,
                  String phone,
                  String email,
                  int candidateType,
                  String majors,
                  int semester,
                  String universityName) {

        super(candidateId,
                firstName,
                lastName,
                birthDate,
                address,
                phone,
                email,
                candidateType);

        this.majors = majors;
        this.semester = semester;
        this.universityName = universityName;
    }

    public String getMajors() {
        return majors;
    }

    public void setMajors(String majors) {
        this.majors = majors;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }
}
