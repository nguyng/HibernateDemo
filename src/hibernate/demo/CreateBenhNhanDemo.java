package hibernate.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import hibernate.demo.entity.BenhNhan;

public class CreateBenhNhanDemo {

	public static void main(String[] args) {
		try {
			// Tạo SessionFactory từ hibernate.cfg.xml
			SessionFactory factory = new Configuration()
					.configure("hibernate.cfg.xml")
					.addAnnotatedClass(BenhNhan.class)
					.buildSessionFactory();
			
			// Tạo Session
			Session session = factory.openSession();
			
			try {
				System.out.println("Bắt đầu transaction...");
				session.beginTransaction();
				
				// Tạo đối tượng BenhNhan mới
				BenhNhan benhNhan1 = new BenhNhan("BN001", "Nguyễn Văn A", 25, "Nam", "Cảm cúm");
				BenhNhan benhNhan2 = new BenhNhan("BN002", "Trần Thị B", 30, "Nữ", "Đau đầu");
				BenhNhan benhNhan3 = new BenhNhan("BN003", "Lê Văn C", 45, "Nam", "Sốt cao");
				
				// Lưu vào database
				System.out.println("Đang lưu bệnh nhân...");
				session.save(benhNhan1);
				session.save(benhNhan2);
				session.save(benhNhan3);
				
				// Commit transaction
				session.getTransaction().commit();
				System.out.println("✅ Đã lưu thành công 3 bệnh nhân!");
				
			} finally {
				session.close();
			}
			
		} catch (Exception e) {
			System.err.println("❌ Lỗi: " + e.getMessage());
			e.printStackTrace();
		}
	}

}