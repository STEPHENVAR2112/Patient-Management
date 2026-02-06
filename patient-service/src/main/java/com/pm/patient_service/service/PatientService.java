package com.pm.patient_service.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.exception.EmailExistsException;
import com.pm.patient_service.exception.IdDoesNotExistException;
import com.pm.patient_service.grpc.BillingServiceGrpcClient;
import com.pm.patient_service.kafka.KafkaProducer;
import com.pm.patient_service.mapper.PatientMapper;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;

@Service
public class PatientService {
	
	private PatientRepository patientRepository;
	
	private BillingServiceGrpcClient billingServiceGrpcClient;
	
	private KafkaProducer kafkaProducer;

	public PatientService(PatientRepository patientRepository,BillingServiceGrpcClient billingServiceGrpcClient, KafkaProducer kafkaProducer) {
		this.patientRepository = patientRepository;
		this.billingServiceGrpcClient=billingServiceGrpcClient;
		this.kafkaProducer=kafkaProducer;
	}
	
	public List<PatientResponseDTO> getPatients(){
		List<Patient> patients = patientRepository.findAll();
		List<PatientResponseDTO> patientDTO=patients.stream().map(patient->PatientMapper.toDTO(patient)).toList();
		return patientDTO;
		
	}
	public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
		//email should be unique
		if(patientRepository.existsByEmail(patientRequestDTO.getEmail()))
			throw new EmailExistsException("The email"+patientRequestDTO.getEmail()+" already exists!");
		
		Patient newPatient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));
		
		billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(), newPatient.getName(), newPatient.getEmail());
		
		kafkaProducer.sendEvent(newPatient);
		
		return PatientMapper.toDTO(newPatient);
	}
	public PatientResponseDTO updatePatient(UUID id,PatientRequestDTO patientRequestDTO) {
		
		Patient patient=patientRepository.findById(id).orElseThrow(()-> new IdDoesNotExistException("there is no patient with this id:"+id));
		
		if(patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id))
			throw new EmailExistsException("The email"+patientRequestDTO.getEmail()+" already exists!");
		
		patient.setAddress(patientRequestDTO.getAddress());
		patient.setName(patientRequestDTO.getName());
		patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
		patient.setEmail(patientRequestDTO.getEmail());
		
		return PatientMapper.toDTO(patientRepository.save(patient)); 
	}
	public void deletePatient(UUID id) {
		patientRepository.deleteById(id);
	}

	public PatientResponseDTO getPatientWithId(UUID id) {
		Optional<Patient> patient = patientRepository.findById(id);
		if(patient==null)
			throw new IdDoesNotExistException("Id doesnt exist:"+id);
		
		return PatientMapper.toDTO(patient.get());
		
	}
}
