package com.oubinlab.ossspringbootstarter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * OssProperties
 *
 * @description:
 * @version: 1.0
 * @author: oubin on 2026/5/17
 */
@Component
@ConfigurationProperties(prefix = "aliyun.oss")
public class OssProperties {
    private String region;
    private String accessKeyId;
    private String accessKeySecret;
    private String bucketName;
    private String customDomain;
    private Integer signUrlExpiration = 3600;

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
    public String getAccessKeyId() {
        return accessKeyId;
    }
    public void setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
    }
    public String getAccessKeySecret() {
        return accessKeySecret;
    }
    public void setAccessKeySecret(String accessKeySecret) {
        this.accessKeySecret = accessKeySecret;
    }
    public String getBucketName() {
        return bucketName;
    }
    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }
    public String getCustomDomain() {
        return customDomain;
    }
    public void setCustomDomain(String customDomain) {
        this.customDomain = customDomain;
    }
    public Integer getSignUrlExpiration() {
        return signUrlExpiration;
    }
    public void setSignUrlExpiration(Integer signUrlExpiration) {
        this.signUrlExpiration = signUrlExpiration;
    }
}