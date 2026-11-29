package com.abs.www.dto.DoctorLanguage;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DoctorLanguageRequest(
	@NotNull(message="Name is required!")
	@Positive(message="Id should be positive")
	 Long languageId
) {}
