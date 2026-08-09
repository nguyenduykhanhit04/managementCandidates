/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * SecurityUtil.java, 10/08/2026
 */
package util;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

/**
 * class dinh nghia lop SecurityUtil dung de chong SQL Injection, encode HTML va ma hoa du lieu
 * @author khanh
 */
public class SecurityUtil {

    // Khai bao cac hang so cho thuat toan ma hoa AES
    private static final String SECRET_KEY_ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final String ENCRYPTION_ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final int ITERATION_COUNT = 65536;
    private static final int KEY_LENGTH = 256;

    /**
     * decription Ham chong SQL Injection cho menh de ORDER BY
     * @author khanh
     *
     * @param tenCot ten cot can sap xep
     * @param danhSachCotChoPhep danh sach cac cot duoc phep sap xep
     * @param cotMacDinh cot mac dinh neu ten cot khong hop le
     * @param tangDan sap xep tang dan (true) hay giam dan (false)
     * @return chuoi ORDER BY an toan
     */
    public static String getSafeOrderBy(String tenCot, List<String> danhSachCotChoPhep, String cotMacDinh, boolean tangDan) {
        String cotAnToan = cotMacDinh;
        if (tenCot != null && danhSachCotChoPhep.contains(tenCot.toLowerCase())) {
            cotAnToan = tenCot.toLowerCase();
        }
        return " ORDER BY " + cotAnToan + (tangDan ? " ASC" : " DESC");
    }

    /**
     * decription Ham ma hoa HTML de chong tan cong XSS
     * @author khanh
     *
     * @param chuoiDauVao chuoi can ma hoa
     * @return chuoi da duoc ma hoa HTML an toan
     */
    public static String encodeHTML(String chuoiDauVao) {
        if (chuoiDauVao == null) {
            return null;
        }
        return chuoiDauVao.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;")
                .replace("/", "&#x2F;");
    }

    /**
     * decription Ham tao chuoi Salt ngau nhien cho ma hoa
     * @author khanh
     *
     * @param doDai do dai cua chuoi salt
     * @return mang byte chua salt
     */
    public static byte[] createSalt(int doDai) {
        SecureRandom ngauNhien = new SecureRandom();
        byte[] salt = new byte[doDai];
        ngauNhien.nextBytes(salt);
        return salt;
    }

    /**
     * decription Ham chuyen doi mang byte thanh chuoi Base64
     * @author khanh
     *
     * @param mangByte mang byte can chuyen doi
     * @return chuoi Base64
     */
    public static String toBase64(byte[] mangByte) {
        return Base64.getEncoder().encodeToString(mangByte);
    }

    /**
     * decription Ham chuyen doi chuoi Base64 thanh mang byte
     * @author khanh
     *
     * @param chuoiBase64 chuoi Base64 can chuyen doi
     * @return mang byte
     */
    public static byte[] fromBase64(String chuoiBase64) {
        return Base64.getDecoder().decode(chuoiBase64);
    }

    /**
     * decription Ham ma hoa du lieu nhay cam bang AES
     * @author khanh
     *
     * @param duLieu du lieu can ma hoa
     * @param matKhau mat khau dung de tao khoa ma hoa
     * @param salt chuoi salt ngau nhien
     * @return chuoi Base64 chua du lieu da ma hoa
     */
    public static String encrypt(String duLieu, String matKhau, byte[] salt) {
        try {
            // Tao khoa bao mat tu mat khau va salt
            KeySpec thongSo = new PBEKeySpec(matKhau.toCharArray(), salt, ITERATION_COUNT, KEY_LENGTH);
            SecretKeyFactory nhaMay = SecretKeyFactory.getInstance(SECRET_KEY_ALGORITHM);
            byte[] mangByteKhoa = nhaMay.generateSecret(thongSo).getEncoded();
            SecretKey khoaBaoMat = new SecretKeySpec(mangByteKhoa, "AES");

            // Khoi tao Cipher
            Cipher boMaHoa = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            byte[] iv = new byte[16];
            new SecureRandom().nextBytes(iv);
            IvParameterSpec thongSoIv = new IvParameterSpec(iv);

            boMaHoa.init(Cipher.ENCRYPT_MODE, khoaBaoMat, thongSoIv);

            // Ma hoa du lieu
            byte[] mangByteDaMaHoa = boMaHoa.doFinal(duLieu.getBytes("UTF-8"));

            // Noi IV vao truoc du lieu da ma hoa
            byte[] ivVaDuLieu = new byte[iv.length + mangByteDaMaHoa.length];
            System.arraycopy(iv, 0, ivVaDuLieu, 0, iv.length);
            System.arraycopy(mangByteDaMaHoa, 0, ivVaDuLieu, iv.length, mangByteDaMaHoa.length);

            return Base64.getEncoder().encodeToString(ivVaDuLieu);
        } catch (Exception loi) {
            throw new RuntimeException("loi khi ma hoa du lieu", loi);
        }
    }

    /**
     * decription Ham giai ma du lieu nhay cam bang AES
     * @author khanh
     *
     * @param duLieuBase64DaMaHoa du lieu da ma hoa dang Base64
     * @param matKhau mat khau da dung khi ma hoa
     * @param salt chuoi salt da dung khi ma hoa
     * @return du lieu goc sau khi giai ma
     */
    public static String decrypt(String duLieuBase64DaMaHoa, String matKhau, byte[] salt) {
        try {
            // Giai ma Base64
            byte[] ivVaDuLieu = Base64.getDecoder().decode(duLieuBase64DaMaHoa);

            // Tach IV va du lieu ma hoa
            byte[] iv = Arrays.copyOfRange(ivVaDuLieu, 0, 16);
            byte[] mangByteDaMaHoa = Arrays.copyOfRange(ivVaDuLieu, 16, ivVaDuLieu.length);

            // Tao lai khoa bao mat
            KeySpec thongSo = new PBEKeySpec(matKhau.toCharArray(), salt, ITERATION_COUNT, KEY_LENGTH);
            SecretKeyFactory nhaMay = SecretKeyFactory.getInstance(SECRET_KEY_ALGORITHM);
            byte[] mangByteKhoa = nhaMay.generateSecret(thongSo).getEncoded();
            SecretKey khoaBaoMat = new SecretKeySpec(mangByteKhoa, "AES");

            // Khoi tao Cipher de giai ma
            Cipher boGiaiMa = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            boGiaiMa.init(Cipher.DECRYPT_MODE, khoaBaoMat, new IvParameterSpec(iv));

            // Giai ma
            byte[] mangByteGoc = boGiaiMa.doFinal(mangByteDaMaHoa);
            return new String(mangByteGoc, "UTF-8");
        } catch (Exception loi) {
            throw new RuntimeException("loi khi giai ma du lieu", loi);
        }
    }
}
