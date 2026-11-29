package com.abs.www.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abs.www.Entity.Admin;
import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.User;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.AdminRepository;
import com.abs.www.Repository.AppointmentRepository;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.HospitalClinicRepository;
import com.abs.www.Repository.PatientRepository;
import com.abs.www.Repository.UserRepository;
@Service
public class AdminService {
	private final AdminRepository ar;
	private final PatientRepository pr;
	private final DoctorRepository dr;
	private final HospitalClinicRepository hr;
	private final AppointmentRepository apr;
	private final UserRepository ur;
	public AdminService(AdminRepository ar,PatientRepository pr,DoctorRepository dr,HospitalClinicRepository hr,AppointmentRepository apr,UserRepository ur) {
		this.ar=ar;
		this.pr=pr;
		this.dr=dr;
		this.hr=hr;
		this.apr=apr;
		this.ur=ur;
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
	@Transactional
	public void getApproval(Long id) {
		
		Doctor d=dr.findById(id).orElseThrow(() ->new ResourceNotFoundException("Not Found!"));
		if(!d.getStatus().equals("PENDING")) {
			throw new IllegalStateException("Only pending doctor profiles can be approved. Current status: " + d.getStatus());
		}
		User user=d.getUser();
		user.setEnabled(true);
		d.setStatus("ACTIVE");
		ur.save(user);
		dr.save(d);
	}
}
