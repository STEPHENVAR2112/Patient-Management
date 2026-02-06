package com.pm.patient_service.controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.dto.validators.CreatePatientValidatorGroup;
import com.pm.patient_service.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "http://localhost:5500" )
@Tag(name = "Patient",description = "API for managing Patients")
public class PatientController {
	PatientService patientService;
	Logger log=LoggerFactory.getLogger(PatientController.class);

	public PatientController(PatientService patientService) {
		this.patientService = patientService;
	}
	
	@GetMapping
	@Operation(description = "Get details of the patients")
	public ResponseEntity<List<PatientResponseDTO>> getPatients(){
		List<PatientResponseDTO> patients = patientService.getPatients();
		
		return ResponseEntity.ok(patients) ;
	}
	
	@GetMapping("/{id}")
	@Operation(description = "Get details of the patient with the id")
	public ResponseEntity<PatientResponseDTO> getPatientWithId(@PathVariable UUID id){
		PatientResponseDTO patient = patientService.getPatientWithId(id);
		
		return ResponseEntity.ok(patient);
	}
	
	@PostMapping
	@Operation(description = "Create a new Patient")
	public ResponseEntity<PatientResponseDTO> createPatient(@Validated({Default.class,CreatePatientValidatorGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO){
		PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDTO);
		log.info("patient is created");
		return ResponseEntity.ok(patientResponseDTO);
	}
	@PutMapping("/{Id}")
	//@Operation(description = "Update a Patient")
	public ResponseEntity<PatientResponseDTO> updatePatient( @PathVariable UUID Id, @Validated(Default.class) @RequestBody PatientRequestDTO patientRequestDTO){
		
		
		return ResponseEntity.ok(patientService.updatePatient(Id, patientRequestDTO));
	}
	@DeleteMapping("/{id}")
	@Operation(description = "Delete a Patient")
	public ResponseEntity<Void> deletePatient(@PathVariable UUID id){
		patientService.deletePatient(id);
		return ResponseEntity.noContent().build();
	}
	
}
