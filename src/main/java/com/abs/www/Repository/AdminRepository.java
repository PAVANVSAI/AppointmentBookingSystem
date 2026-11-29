package com.abs.www.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.*;

public interface AdminRepository extends JpaRepository<Admin,Long> {

}
