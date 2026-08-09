/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Experience.java, 10/08/2026
 */
package model;

/**
 * class dinh nghia lop Experience ke thua tu Candidate
 * @author khanh
 */
public class Experience extends Candidate {
    private int expInYear;
    private String professionalSkill;

    /**
     * decription Ham khoi tao cho Experience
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
     * @param expInYear so nam kinh nghiem
     * @param professionalSkill ky nang chuyen mon
     */
    public Experience(String candidateId, String firstName,
                      String lastName, int birthDate,
                      String address, String phone,
                      String email, int candidateType,
                      int expInYear, String professionalSkill
                      ) {
        super(candidateId, firstName, lastName, birthDate,
                address, phone, email, candidateType
        );
        this.expInYear = expInYear;
        this.professionalSkill = professionalSkill;
    }

    public int getExpInYear() {
        return expInYear;
    }

    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    public String getProfessionalSkill() {
        return professionalSkill;
    }

    public void setProfessionalSkill(String professionalSkill) {
        this.professionalSkill = professionalSkill;
    }
}
