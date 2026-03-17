package edu.pe.cibertec.dao.repository;

import edu.pe.cibertec.dto.model.CursoDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.Arrays;
import java.util.List;

@Repository
public class CursoDAO
{
	@Getter
	@Setter
	private RestTemplate restTemplate;
	@Value("${uri.rest.curso}")
	private String       uri;
	
	public CursoDAO()
	{
		restTemplate = new RestTemplate();
	}
	
	public List<CursoDTO> getAllCursos()
	{
		URI        myURI       = URI.create(uri);
		CursoDTO[] arrayCursos = getRestTemplate().getForEntity(myURI.toString(), CursoDTO[].class).getBody();
		List<CursoDTO> listCursos  = Arrays.asList(arrayCursos);
		return listCursos;
	}
	
	public CursoDTO getCurso(Integer idCurso)
	{
		CursoDTO curso = restTemplate.getForObject(uri + "/" + idCurso, CursoDTO.class);
		return curso;
	}
	
	public void removeCurso(Integer idCurso)
	{
		restTemplate.delete(uri + "/" + idCurso);
	}
	
	public void saveCurso(CursoDTO curso)
	{
		restTemplate.postForObject(uri, curso, CursoDTO.class);
	}
}
