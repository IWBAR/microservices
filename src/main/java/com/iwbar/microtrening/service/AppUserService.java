package com.iwbar.microtrening.service;


import com.iwbar.grpc.CreateDocumentGrpcGrpc;
import com.iwbar.grpc.DocumentProto;
import com.iwbar.microtrening.dto.AppUserDto;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserService {

    @GrpcClient("appUserGrpcService")
    private CreateDocumentGrpcGrpc.CreateDocumentGrpcBlockingStub blockingStub;

    public DocumentProto.DocumentResponse createDocument(AppUserDto userDTO) {

        DocumentProto.DocumentRequest request = DocumentProto.DocumentRequest.newBuilder()
                .setName(userDTO.getName())
                .setPassport(userDTO.getPassport())
                .build();
        return blockingStub.createDocument(request);
    }

}
