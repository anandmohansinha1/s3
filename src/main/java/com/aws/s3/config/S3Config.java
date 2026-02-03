package com.aws.s3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
public class S3Config {

    @Bean
    public S3Client getS3Client() {
      /*  AwsBasicCredentials credentials = AwsBasicCredentials.create(
                "YOUR_ACCESS_KEY_ID",
                "YOUR_SECRET_ACCESS_KEY"
        );*/

        return S3Client.builder()
                .region(Region.AP_SOUTH_1) // Change to your actual bucket region
                //.credentialsProvider(ProfileCredentialsProvider.create("default"))
                .build();
    }

    @Bean
    public S3Presigner s3Presigner() {
        return S3Presigner.builder()
                .region(Region.AP_SOUTH_1)
                .build();
    }

}
