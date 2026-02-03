package com.aws.s3.controller;

import com.aws.s3.service.S3Service;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/s3")
public class S3Controller {
    private final S3Service s3Service;

    public S3Controller(S3Service s3Service){
        this.s3Service = s3Service;
    }

    @PostMapping("/access-denied")
    public String accessDenied() {
        System.out.println("AWS_ACCESS_KEY_ID:-------------------------------- " + System.getenv("AWS_ACCESS_KEY_ID"));
        System.out.println("User Home: " + System.getProperty("user.home"));
        s3Service.uploadWithPossibleAccessDenied();
        return "Uploaded (or failed)";
    }
    @GetMapping("/download")
    public ResponseEntity<byte[]> download(@RequestParam String key) {

        byte[] data = s3Service.downloadFile(key);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + key + "\"")
                .body(data);
    }

}
