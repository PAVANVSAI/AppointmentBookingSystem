package com.abs.www.Service;

import java.util.List;
import com.abs.www.entity.*;
import com.abs.www.Repository.LanguageRepository;

public class LanguageService {
	private final LanguageRepository lr;
	public LanguageService(LanguageRepository lr) {
		this.lr=lr;
	}
	public List<Language> getAllLanguage() {
		return lr.findAll();
	}
	public Language getLanguageById(Long id) {
		return lr.findById(id).orElse(null);
	}
	public Language createLanguage(Language a) {
		return lr.save(a);
	}
	public void deleteLanguage(Long id) {
		lr.deleteById(id);
	}
}
