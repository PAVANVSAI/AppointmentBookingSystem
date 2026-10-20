package com.abs.www.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.abs.www.Repository.AdminRepository;
import com.abs.www.Repository.AppointmentRepository;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.HospitalClinicRepository;
import com.abs.www.Repository.PatientRepository;
import com.abs.www.entity.Admin;
@Service
public class AdminService {
	private final AdminRepository ar;
	private final PatientRepository pr;
	private final DoctorRepository dr;
	private final HospitalClinicRepository hr;
	private final AppointmentRepository apr;
	public AdminService(AdminRepository ar,PatientRepository pr,DoctorRepository dr,HospitalClinicRepository hr,AppointmentRepository apr) {
		this.ar=ar;
		this.pr=pr;
		this.dr=dr;
		this.hr=hr;
		this.apr=apr;
	}
	public List<Admin> getAllAdmins() {
		return ar.findAll();
	}
	public Admin getAdminById(Long id) {
		return ar.findById(id).orElse(null);
	}
	public Admin createAdmin(Admin a) {
		return ar.save(a);
	}
	public void deleteAdmin(Long id) {
		ar.deleteById(id);
	}
	public Map<String,Integer> getCounts() {
		Map<String,Integer> count=new HashMap<>();
		int c1=(int) pr.count();
		int c2=(int) dr.count();
		int c3=(int) hr.count();
		int c4=(int) apr.count();
		count.put("patientCount",c1);
		count.put("doctorCount",c2);
		count.put("hospitalCount",c3);
		count.put("appointmentCount",c4);
		return count;
	}
}
