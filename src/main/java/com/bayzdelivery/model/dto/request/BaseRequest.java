package com.bayzdelivery.model.dto.request;


import java.time.Instant;

/**
 * BaseRequest is a parent class for all incoming API requests.
 *
 * Purpose:
 * - Holds common metadata sent by client (especially mobile apps)
 * - Helps in request tracing, debugging, and analytics
 * - Ensures consistency across all request DTOs
 */
public class BaseRequest {
    /** Unique ID for tracking request across systems */
    private String requestId;

    /** Timestamp when request was generated on client side */
    private Instant requestTime;

    /** Mobile device identifier */
    private String deviceId;

    /** App version (useful for backward compatibility) */
    private String appVersion;

    /** Platform of client (ANDROID / IOS / WEB) */
    private String platform;

    /** Locale or language preference (e.g., en, ur) */
    private String locale;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Instant getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Instant requestTime) {
        this.requestTime = requestTime;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public String toString() {
        return "BaseRequest{" +
                "requestId='" + requestId + '\'' +
                ", requestTime=" + requestTime +
                ", deviceId='" + deviceId + '\'' +
                ", appVersion='" + appVersion + '\'' +
                ", platform='" + platform + '\'' +
                ", locale='" + locale + '\'' +
                '}';
    }
}
