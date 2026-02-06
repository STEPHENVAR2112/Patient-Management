package com.pm.patient_service.grpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import billing.BillingServiceGrpc.BillingServiceBlockingStub;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

@Service
public class BillingServiceGrpcClient extends BillingServiceImplBase{
	private final BillingServiceBlockingStub blockingStub;
	
	Logger log = LoggerFactory.getLogger(BillingServiceGrpcClient.class);
	
	public BillingServiceGrpcClient(@Value("${billing.service.address:localhost}") String serverAddress,
									@Value("${billing.service.grpc.port:9001}") int serverPort) {
		log.info("connected to billing service Grpc serrvice at {}:{}",serverAddress,serverPort);
		
		ManagedChannel channel = ManagedChannelBuilder.forAddress(serverAddress, serverPort)
				.usePlaintext().build();
		
		blockingStub = BillingServiceGrpc.newBlockingStub(channel);
		
		
	}
	
	public BillingResponse createBillingAccount(String patientId,String name,String email) {
		BillingRequest request =  BillingRequest.newBuilder()
									.setPatientId(patientId)
									.setName(name)
									.setEmail(email)
									.build();
		BillingResponse response = blockingStub.createBillingAccount(request);
		log.info("recieved response from billing service via grpc:{}",response);
		return response;
	}
	
}
