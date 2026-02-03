package com.aws.s3.service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service {
    private final S3Client s3Client;
    private final String bucket = "my-test-s3-bucket202602";
    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public void uploadWithPossibleAccessDenied(){

        s3Client.putObject(
                PutObjectRequest.builder().bucket(bucket).key("kms-test.txt").build(), RequestBody.fromString("KMS test")
        );

    }



    public byte[] downloadFile(String key){
        GetObjectRequest request = GetObjectRequest.builder().bucket(bucket).key(key).build();
        ResponseBytes<GetObjectResponse> objectBytes =
                s3Client.getObjectAsBytes(request);
        return objectBytes.asByteArray();
    }

}
