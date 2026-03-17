package edu.pe.cibertec.controller;

import edu.pe.cibertec.dto.model.CursoDTO;
import edu.pe.cibertec.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CursoCotroller
{
	@Autowired
	private CursoService cursoService;
	
	@RequestMapping (value = {"/","cursoListar"})
	public ModelAndView listarCursos ()
	{
		ModelAndView model = new ModelAndView("listarCursos", "lista", cursoService.getAllCursos());
		model.addObject("cursoBean", new CursoDTO());
		return model;
	}
	
	@RequestMapping("cursoGrabar")
	public ModelAndView cursoGrabar(@ModelAttribute("cursoBean") CursoDTO curso) {
		ModelAndView model = new ModelAndView("curso");
		cursoService.saveCurso(curso);
		model.addObject("lista", cursoService.getAllCursos());
		model.addObject("cursoBean", new CursoDTO());
		
		return model;
	}
	
	@RequestMapping("cursoEliminar")
	public ModelAndView cursoEliminar(@RequestParam("codigo") int codigo) {
		cursoService.removeCurso(codigo);
		return new ModelAndView("redirect:cursoListar");
	}
	
}
