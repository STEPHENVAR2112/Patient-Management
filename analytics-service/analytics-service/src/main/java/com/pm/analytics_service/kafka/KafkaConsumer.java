package com.pm.analytics_service.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.google.protobuf.InvalidProtocolBufferException;

import patient.events.PatientEvent;

@Service
public class KafkaConsumer {
	
	Logger log = LoggerFactory.getLogger(KafkaConsumer.class);
	
	@KafkaListener(topics = "patient",groupId = "analytics-service")
	public void consumeEvent(byte[] event) {
		try {
			PatientEvent patientEvent = PatientEvent.parseFrom(event);
			
			//patient-analytics business logic
			log.info("recieved pateint event : [patientId]={} [name]={} [email]={}"
					,patientEvent.getPatientId()
					,patientEvent.getName()
					,patientEvent.getEmail());
			
		} catch (InvalidProtocolBufferException e) {
			e.printStackTrace();
		}
	}
}
