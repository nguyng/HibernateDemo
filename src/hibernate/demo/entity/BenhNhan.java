package hibernate.demo.entity;

import javax.persistence.*;

@Entity
@Table(name = "benhnhan")
public class BenhNhan {
    
    @Id
    @Column(name = "ma_bn")
    private String maBn;
    
    @Column(name = "ho_ten")
    private String hoTen;
    
    @Column(name = "tuoi")
    private int tuoi;
    
    @Column(name = "gioi_tinh")
    private String gioiTinh;
    
    @Column(name = "benh")
    private String benh;
    
    // Constructor mặc định
    public BenhNhan() {
    }
    
    // Constructor có tham số
    public BenhNhan(String maBn, String hoTen, int tuoi, String gioiTinh, String benh) {
        this.maBn = maBn;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.benh = benh;
    }
    
    // Getter và Setter
    public String getMaBn() {
        return maBn;
    }
    
    public void setMaBn(String maBn) {
        this.maBn = maBn;
    }
    
    public String getHoTen() {
        return hoTen;
    }
    
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    
    public int getTuoi() {
        return tuoi;
    }
    
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }
    
    public String getGioiTinh() {
        return gioiTinh;
    }
    
    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }
    
    public String getBenh() {
        return benh;
    }
    
    public void setBenh(String benh) {
        this.benh = benh;
    }
    
    @Override
    public String toString() {
        return "BenhNhan{" +
                "maBn='" + maBn + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", tuoi=" + tuoi +
                ", gioiTinh='" + gioiTinh + '\'' +
                ", benh='" + benh + '\'' +
                '}';
    }
}