/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Fresher.java, 10/08/2026
 */
package model;

/**
 * class dinh nghia lop Fresher ke thua tu Candidate
 * @author khanh
 */
public class Fresher extends Candidate {
    private int graduationDate;
    private String graduationRank;
    private String education;

    /**
     * decription Ham khoi tao cho Fresher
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
     * @param graduationDate nam tot nghiep
     * @param graduationRank xep loai tot nghiep
     * @param education truong tot nghiep
     */
    public Fresher(String candidateId,
                   String firstName,
                   String lastName,
                   int birthDate,
                   String address,
                   String phone,
                   String email,
                   int candidateType,
                   int graduationDate,
                   String graduationRank,
                   String education) {

        super(candidateId,
                firstName,
                lastName,
                birthDate,
                address,
                phone,
                email,
                candidateType);

        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
        this.education = education;
    }

    public int getGraduationDate() {
        return graduationDate;
    }

    public void setGraduationDate(int graduationDate) {
        this.graduationDate = graduationDate;
    }

    public String getGraduationRank() {
        return graduationRank;
    }

    public void setGraduationRank(String graduationRank) {
        this.graduationRank = graduationRank;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }
}
