package com.ToDo.List.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UsuarioController {
// 	Criação de um usuario com injeção de dependencia
//	@Autowired
//	UsuarioRepository usuarioRepository;
//	
//	@GetMapping
//	public List<Usuario> mostrarTudo() {
//		List<Usuario> lista = usuarioRepository.findAll();
//		return lista;
//	}
	@PostMapping("/Hello")
	public String mensagem(@RequestBody String mensagem) {
		return "hello spring botas!!!";
	}
}
