package edu.pe.cibertec.dto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown=true)
public class CursoDTO
{
	private Integer   id;
	private Integer   alumnosAct;
	private Integer   alumnosMin;
	private Integer   estado;
	private LocalDate fechaInicio;
	private String    nomCurso;
}