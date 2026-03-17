package edu.pe.cibertec.services;

import edu.pe.cibertec.dao.repository.CursoDAO;
import edu.pe.cibertec.dto.model.CursoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService
{
	@Autowired
	private CursoDAO cursoDAO;
	
	public List<CursoDTO> getAllCursos()
	{
		List<CursoDTO> cursos = cursoDAO.getAllCursos();
		return cursos;
	}
	
	public CursoDTO getCurso(Integer id)
	{
		CursoDTO curso = cursoDAO.getCurso(id);
		return curso;
	}
	
	public void saveCurso(CursoDTO curso)
	{
		cursoDAO.saveCurso(curso);
	}
	
	public void removeCurso(Integer id)
	{
		cursoDAO.removeCurso(id);
	}
}
