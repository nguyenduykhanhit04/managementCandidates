/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * TestSecurity.java, 10/08/2026
 */
import util.SecurityUtil;
import java.util.Arrays;
import java.util.List;

/**
 * class dinh nghia lop TestSecurity dung de kiem thu cac ham bao mat
 * @author khanh
 */
public class TestSecurity {

    /**
     * decription Ham chinh de chay kiem thu
     * @author khanh
     *
     * @param args tham so dong lenh
     */
    public static void main(String[] args) {
        System.out.println("=== 1. TEST CHONG SQL INJECTION (ORDER BY) ===");
        List<String> danhSachCot = Arrays.asList("first_name", "last_name", "birth_date");
        
        // Truong hop hop le
        String sqlAnToan1 = SecurityUtil.getSafeOrderBy("last_name", danhSachCot, "first_name", false);
        System.out.println("Input: 'last_name' -> SQL: " + sqlAnToan1);
        
        // Truong hop bi chen ma doc (SQL Injection)
        String dauVaoMaDoc = "last_name; DROP TABLE candidate;--";
        String sqlAnToan2 = SecurityUtil.getSafeOrderBy(dauVaoMaDoc, danhSachCot, "first_name", true);
        System.out.println("Input (Ma doc): '" + dauVaoMaDoc + "' -> SQL An toan: " + sqlAnToan2);
        System.out.println();


        System.out.println("=== 2. TEST MA HOA HTML (CHONG XSS) ===");
        String htmlGoc = "<script>alert('Bi hack!');</script> & \"xin chao\"";
        String htmlDaMaHoa = SecurityUtil.encodeHTML(htmlGoc);
        System.out.println("Chuoi goc: " + htmlGoc);
        System.out.println("Chuoi an toan cho web: " + htmlDaMaHoa);
        System.out.println();


        System.out.println("=== 3. TEST MA HOA DU LIEU NHAY CAM (AES-256) ===");
        String duLieuCanBaoVe = "0940394436"; // Vi du: So dien thoai hoac mat khau
        String matKhauBiMat = "my_super_secret_password";
        
        // Sinh ra 1 chuoi Salt ngau nhien va luu tru no
        byte[] salt = SecurityUtil.createSalt(16);
        System.out.println("Salt (Base64) sinh ra: " + SecurityUtil.toBase64(salt));

        // Tien hanh ma hoa
        String duLieuDaMaHoa = SecurityUtil.encrypt(duLieuCanBaoVe, matKhauBiMat, salt);
        System.out.println("Du lieu sau khi ma hoa: " + duLieuDaMaHoa);

        // Tien hanh giai ma de kiem tra lai
        String duLieuDaGiaiMa = SecurityUtil.decrypt(duLieuDaMaHoa, matKhauBiMat, salt);
        System.out.println("Du lieu sau khi giai ma: " + duLieuDaGiaiMa);
        
        // Thu giai ma voi password sai (Se quang loi)
        try {
            System.out.println("\nThu giai ma voi sai Password...");
            SecurityUtil.decrypt(duLieuDaMaHoa, "wrong_password", salt);
        } catch (Exception loi) {
            System.out.println("Ket qua: Khong the giai ma (Bao ve thanh cong!) - " + loi.getMessage());
        }
    }
}
