package com.doctormanagement.repository;

import com.doctormanagement.model.Doctor;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {
    private static List<Doctor> doctors = new ArrayList<>();

    public DoctorRepository() {
        if (doctors.isEmpty()) {
            doctors.add(new Doctor(1, "Dr. Nguyễn Văn A", "Nội khoa", 10, "0912345678", "Hà Nội", "avatar1.jpeg"));
            doctors.add(new Doctor(2, "Dr. Trần Thị B", "Nhi khoa", 5, "0987654321", "TP.HCM", "avatar2.jpeg"));
            doctors.add(new Doctor(3, "Dr. Lê Văn C", "Ngoại khoa", 15, "0901234567", "Đà Nẵng", "avatar3.jpeg"));
            doctors.add(new Doctor(4, "Dr. Phạm Thị D", "Da liễu", 8, "0934567890", "Cần Thơ", "avatar4.jpeg"));
            doctors.add(new Doctor(5, "Dr. Hoàng Văn E", "Nhãn khoa", 12, "0956789012", "Hải Phòng", "avatar5.jpeg"));
        }
    }

    public List<Doctor> findAll() {
        return doctors;
    }
}