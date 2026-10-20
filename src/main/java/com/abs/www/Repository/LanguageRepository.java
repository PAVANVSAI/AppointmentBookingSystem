package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Language;

public interface LanguageRepository extends JpaRepository<Language,Long> {

}
