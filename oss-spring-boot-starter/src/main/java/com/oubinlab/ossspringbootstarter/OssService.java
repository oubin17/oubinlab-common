package com.oubinlab.ossspringbootstarter;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.OSSClientBuilder;
import com.aliyun.sdk.service.oss2.credentials.CredentialsProvider;
import com.aliyun.sdk.service.oss2.credentials.StaticCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.DeleteObjectRequest;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.models.PutObjectResult;
import com.aliyun.sdk.service.oss2.transport.InputStreamBinaryData;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;

import java.io.InputStream;

/**
 * OssService
 *
 * @description:
 * @version: 1.0
 * @author: oubin on 2026/5/17
 */
@Service
@ConditionalOnBean(OssProperties.class)
public class OssService implements InitializingBean {

    private static final Logger log = LoggerFactory.getLogger(OssService.class);

    private OssProperties ossProperties;

    private OSSClient client;

    /**
     * 上传文件
     *
     * @param inputStream 文件输入流
     * @param fileSize 文件大小
     * @param filePath 文件路径
     */
    public void upload(InputStream inputStream, Long fileSize, String filePath) {
        log.info("上传文件开始，文件路径：{}", filePath);
        PutObjectRequest putObjectRequest = PutObjectRequest.newBuilder()
                .bucket(ossProperties.getBucketName())
                .key(filePath)
                .body(new InputStreamBinaryData(inputStream, fileSize))
                .build();

        try {
            PutObjectResult result = client.putObject(putObjectRequest);
            log.info("文件上传成功，上传结果: {}", result);
        } finally {
            try {
                inputStream.close();
            } catch (Exception e) {
                log.error("关闭输入流失败: ", e);
            }
        }
    }

    /**
     * 删除文件
     * @param filePath 文件路径
     */
    public void delete(String filePath) {
        log.info("删除文件开始，文件路径：{}", filePath);
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.newBuilder()
                .bucket(ossProperties.getBucketName())
                .key(filePath)
                .build();

        client.deleteObject(deleteObjectRequest);
    }

    /**
     * 获取文件url
     * @param filePath 文件路径
     * @return
     */
    public String getFileUrl(String filePath) {
        return "https://" + ossProperties.getBucketName() + ".oss-" + ossProperties.getRegion() + ".aliyuncs.com/" + filePath;
    }


    @Autowired
    public void setOssProperties(OssProperties ossProperties) {
        this.ossProperties = ossProperties;
    }

    @Override
    public void afterPropertiesSet() throws Exception {

        CredentialsProvider provider = new StaticCredentialsProvider(ossProperties.getAccessKeyId(), ossProperties.getAccessKeySecret());
        OSSClientBuilder clientBuilder = OSSClient.newBuilder()
                .credentialsProvider(provider)
                .region(ossProperties.getRegion());

        client = clientBuilder.build();
    }

    @PreDestroy
    public void destroy() throws Exception {
        if (client != null) {
            client.close();
        }
    }
}
