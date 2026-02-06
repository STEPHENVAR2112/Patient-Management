package com.pm.billing_service.grpc;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceImplBase{
	
	Logger log =  LoggerFactory.getLogger(BillingGrpcService.class);
	 @Override
	public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponse> responseObserver) {
		log.info("recieved billingRequest obj from patient service  "+request.toString());
		
		//billing logic
		
		BillingResponse response = BillingResponse.newBuilder()
												.setAccountId("12345")
												.setStatus("Active")
												.build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
}
