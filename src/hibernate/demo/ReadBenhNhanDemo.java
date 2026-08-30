package hibernate.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import hibernate.demo.entity.BenhNhan;

public class ReadBenhNhanDemo {

	public static void main(String[] args) {
		try {
			// Tạo SessionFactory
			SessionFactory factory = new Configuration()
					.configure("hibernate.cfg.xml")
					.addAnnotatedClass(BenhNhan.class)
					.buildSessionFactory();
			
			// Tạo Session
			Session session = factory.openSession();
			
			try {
				System.out.println("Bắt đầu transaction...");
				session.beginTransaction();
				
				// Đọc bệnh nhân theo mã
				String maBn = "BN001";
				BenhNhan benhNhan = session.get(BenhNhan.class, maBn);
				
				if (benhNhan != null) {
					System.out.println("✅ Tìm thấy bệnh nhân:");
					System.out.println(benhNhan);
				} else {
					System.out.println("❌ Không tìm thấy bệnh nhân với mã: " + maBn);
				}
				
				// Commit transaction
				session.getTransaction().commit();
				
			} finally {
				session.close();
			}
			
		} catch (Exception e) {
			System.err.println("❌ Lỗi: " + e.getMessage());
			e.printStackTrace();
		}
	}
}