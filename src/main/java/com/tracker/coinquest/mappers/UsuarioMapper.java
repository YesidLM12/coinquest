package com.tracker.coinquest.mappers;

import com.tracker.coinquest.dto.RegistroRequestDTO;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.utils.PasswordUtil;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class UsuarioMapper {
	
	public static Usuario toEntity(RegistroRequestDTO dto) {
		return Usuario.builder()
						.username( dto.username() )
						.email( dto.email() )
		        .avatar(dto.avatar())
						.password(PasswordUtil.hashPassword( dto.password() ) )
						.moneda( dto.moneda() )
		        .fecha_registro(LocalDate.now())
						.build();
	}
}
