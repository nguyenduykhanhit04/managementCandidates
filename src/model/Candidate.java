/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * Candidate.java, 10/08/2026
 */
package model;

/**
 * class dinh nghia lop Candidate chua thong tin chung cua ung vien
 * @author khanh
 */
public abstract class Candidate {
    private String candidateId;
    private String firstName;
    private String lastName;
    private int birthDate;
    private String address;
    private String phone;
    private String email;
    private int candidateType;

    /**
     * decription Ham khoi tao cho Candidate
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
     */
    public Candidate(String candidateId, String firstName,
                     String lastName, int birthDate,
                     String address, String phone,
                     String email, int candidateType
    ) {
        this.candidateId = candidateId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.candidateType = candidateType;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(int birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCandidateType() {
        return candidateType;
    }

    public void setCandidateType(int candidateType) {
        this.candidateType = candidateType;
    }

    /**
     * decription Ham lay ten day du cua ung vien
     * @author khanh
     *
     * @return ten day du
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
