package com.nttdata.training.CSCCMS.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientRequestDTO {

	@NotBlank(message = "Client name must not be blank")
	@Size(max = 100, message = "Client name cannot exceed 100 characters")
	private String name;

	@NotBlank(message = "Client email must be valid")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "Phone number is required")
	@Pattern(
			regexp = "^[6-9][0-9]{9}$"
			)
	private String number;

}
