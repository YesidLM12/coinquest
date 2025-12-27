package com.tracker.coinquest.services;

import com.tracker.coinquest.repositories.UserProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GamificacionService {

	private final UserProgressRepository userProgressRepository;
	private final UsuarioService usuarioService;


}
