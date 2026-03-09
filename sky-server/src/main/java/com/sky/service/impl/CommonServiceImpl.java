package com.sky.service.impl;

import com.sky.properties.MinioProperties;
import com.sky.service.CommonService;
import io.minio.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommonServiceImpl implements CommonService {

    private final MinioClient minioClient;

    private final MinioProperties minioProperties;

    @Override
    public String upload(MultipartFile file) {
        try {
            boolean bucketExit  =minioClient.bucketExists(
                    BucketExistsArgs.builder().
                            bucket(minioProperties.getBucketName()).
                            build()
            );
            // 如果桶不存在
            if (!bucketExit) {
                //创建桶名字为minioProperties.bucketName的桶
                minioClient.makeBucket(
                        MakeBucketArgs.builder().
                                bucket(minioProperties.getBucketName()).
                                build()
                );
                log.info("创建桶:{}", minioProperties.getBucketName());
                //为这个桶设置权限
                minioClient.setBucketPolicy(
                        SetBucketPolicyArgs.builder().
                                bucket(minioProperties.getBucketName()).
                                config(CommonServiceImpl.getBucketPolicyConfig(minioProperties.getBucketName())).
                                build()
                );
            }

            String fileName = String.join("/", new SimpleDateFormat("yyyyMMdd").format(new Date()),
                    UUID.randomUUID().toString() + file.getOriginalFilename());

            minioClient.putObject(PutObjectArgs.
                    builder().
                    bucket(minioProperties.getBucketName()).
                    object(fileName).
                    stream(file.getInputStream(), file.getSize(), -1).
                    contentType(file.getContentType()).
                    build());
            // 给前端返回图片url
            return String.join("/", minioProperties.getEndpoint(), minioProperties.getBucketName(), fileName);

        }catch (Exception e) {
            log.info("Minio bucket exists error");
        }
        return "";
    }

    private static String getBucketPolicyConfig(String bucketName) {
        return  """
            {
              "Statement" : [ {
                "Action" : "s3:GetObject",
                "Effect" : "Allow",
                "Principal" : "*",
                "Resource" : "arn:aws:s3:::%s/*"
              } ],
              "Version" : "2012-10-17"
            }
            """.formatted(bucketName);
    }
}
