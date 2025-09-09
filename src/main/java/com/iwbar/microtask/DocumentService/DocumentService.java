package com.iwbar.microtask.DocumentService;


import com.iwbar.grpc.CreateDocumentGrpcGrpc;
import com.iwbar.grpc.DocumentProto;
import com.iwbar.microtask.documentStatuses.DocumentStatuses;
import com.iwbar.microtask.entity.Document;
import com.iwbar.microtask.repository.DocumentRepository;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@GrpcService
@RequiredArgsConstructor
public class DocumentService extends CreateDocumentGrpcGrpc.CreateDocumentGrpcImplBase {

    @Autowired
    private DocumentRepository documentRepository;

    @Override
    public void createDocument(DocumentProto.DocumentRequest request,
                               StreamObserver<DocumentProto.DocumentResponse> responseObserver) {

        Document document = new Document();
        document.setOwnerUsername(request.getName());
        document.setUuidOfDoc((UUID.nameUUIDFromBytes(request.getPassportBytes().toByteArray())).toString());
        documentRepository.save(document);

        DocumentProto.DocumentResponse response;
        if (documentRepository.existsById(document.getDocId())) {
            response = DocumentProto.DocumentResponse.newBuilder()
                    .setDocumentResponse(DocumentStatuses.SUCCESSFULLY.toString())
                    .build();
        } else {
            response = DocumentProto.DocumentResponse.newBuilder().
                    setDocumentResponse(DocumentStatuses.DECLINED.toString())
                    .build();
        }
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
