package com.tplink.tpm5.component.account.feedback.bean;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;
import rd.b;

public class FaqsParamBean {
    private String appLogFileName;
    @SerializedName("App-Type")
    private String appType;
    private String appVersion;
    private String area;
    @SerializedName("Authorization")
    private String authorization;
    private String country;
    private String deviceId;
    private String dutLogFileName;
    private ErrorInfoBean errorInfo;
    private String firmwareVersion;
    private String hardwareVersion;

    /* renamed from: id  reason: collision with root package name */
    private String f58417id;
    private String mobileOsVersion;
    private String mobileType;
    private String modeltype;
    private String name;
    @SerializedName("Platform")
    private String platform;
    private String productModel;
    private String productType;
    private Boolean showISPContactInfo;
    private String timeStamp;
    private String token;
    private Boolean uploadLogSupport;

    public static class ErrorInfoBean {
        private String errorCode;
        private String errorContent;
        private String errorPage;

        public ErrorInfoBean() {
        }

        public ErrorInfoBean(String str, String str2, String str3) {
            this.errorPage = str;
            this.errorContent = str2;
            this.errorCode = str3;
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public String getErrorContent() {
            return this.errorContent;
        }

        public String getErrorPage() {
            return this.errorPage;
        }

        public void setErrorCode(String str) {
            this.errorCode = str;
        }

        public void setErrorContent(String str) {
            this.errorContent = str;
        }

        public void setErrorPage(String str) {
            this.errorPage = str;
        }
    }

    private static String getRsaEncryptData(String str) {
        try {
            return new String(Base64.encode(new c.b().d(PlainEncryptKeyDelegate.e()).a().i(str), 2), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private static String urlParamsEncode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getAppLogFileName() {
        return this.appLogFileName;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getArea() {
        return this.area;
    }

    public String getAuthorization() {
        return this.authorization;
    }

    public String getCountry() {
        return this.country;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDutLogFileName() {
        return this.dutLogFileName;
    }

    public ErrorInfoBean getErrorInfo() {
        return this.errorInfo;
    }

    public String getFaqsPostBody() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params", urlParamsEncode(getRsaEncryptData(toString())));
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public String getId() {
        return this.f58417id;
    }

    public String getMobileOsVersion() {
        return this.mobileOsVersion;
    }

    public String getMobileType() {
        return this.mobileType;
    }

    public String getModeltype() {
        return this.modeltype;
    }

    public String getName() {
        return this.name;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getProductModel() {
        return this.productModel;
    }

    public String getProductType() {
        return this.productType;
    }

    public Boolean getShowISPContactInfo() {
        return this.showISPContactInfo;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public String getToken() {
        return this.token;
    }

    public Boolean getUploadLogSupport() {
        return this.uploadLogSupport;
    }

    public void setAppLogFileName(String str) {
        this.appLogFileName = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setArea(String str) {
        this.area = str;
    }

    public void setAuthorization(String str) {
        this.authorization = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDutLogFileName(String str) {
        this.dutLogFileName = str;
    }

    public void setErrorInfo(ErrorInfoBean errorInfoBean) {
        this.errorInfo = errorInfoBean;
    }

    public void setErrorInfoJson(String str) {
        this.errorInfo = (ErrorInfoBean) b.a().n(str, ErrorInfoBean.class);
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setId(String str) {
        this.f58417id = str;
    }

    public void setMobileOsVersion(String str) {
        this.mobileOsVersion = str;
    }

    public void setMobileType(String str) {
        this.mobileType = str;
    }

    public void setModeltype(String str) {
        this.modeltype = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setProductModel(String str) {
        this.productModel = str;
    }

    public void setProductType(String str) {
        this.productType = str;
    }

    public void setShowISPContactInfo(Boolean bool) {
        this.showISPContactInfo = bool;
    }

    public void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUploadLogSupport(Boolean bool) {
        this.uploadLogSupport = bool;
    }

    public String toString() {
        FaqsParamBean faqsParamBean = new FaqsParamBean();
        if (!TextUtils.isEmpty(this.modeltype)) {
            faqsParamBean.setModeltype(this.modeltype);
        } else {
            faqsParamBean.setModeltype("");
        }
        if (!TextUtils.isEmpty(this.area)) {
            faqsParamBean.setArea(this.area);
        } else {
            faqsParamBean.setArea("");
        }
        if (!TextUtils.isEmpty(this.timeStamp)) {
            faqsParamBean.setTimeStamp(this.timeStamp);
        } else {
            faqsParamBean.setTimeStamp("");
        }
        if (!TextUtils.isEmpty(this.country)) {
            faqsParamBean.setCountry(this.country);
        } else {
            faqsParamBean.setCountry("");
        }
        if (!TextUtils.isEmpty(this.appVersion)) {
            faqsParamBean.setAppVersion(this.appVersion);
        } else {
            faqsParamBean.setAppVersion("");
        }
        if (!TextUtils.isEmpty(this.mobileOsVersion)) {
            faqsParamBean.setMobileOsVersion(this.mobileOsVersion);
        } else {
            faqsParamBean.setMobileOsVersion("");
        }
        if (!TextUtils.isEmpty(this.f58417id)) {
            faqsParamBean.setId(this.f58417id);
        } else {
            faqsParamBean.setId("");
        }
        if (!TextUtils.isEmpty(this.name)) {
            faqsParamBean.setName(this.name);
        } else {
            faqsParamBean.setName("");
        }
        if (!TextUtils.isEmpty(this.productModel)) {
            faqsParamBean.setProductModel(this.productModel);
        } else {
            faqsParamBean.setProductModel("");
        }
        if (!TextUtils.isEmpty(this.productType)) {
            faqsParamBean.setProductType(this.productType);
        } else {
            faqsParamBean.setProductType("");
        }
        if (!TextUtils.isEmpty(this.hardwareVersion)) {
            faqsParamBean.setHardwareVersion(this.hardwareVersion);
        } else {
            faqsParamBean.setHardwareVersion("");
        }
        if (!TextUtils.isEmpty(this.firmwareVersion)) {
            faqsParamBean.setFirmwareVersion(this.firmwareVersion);
        } else {
            faqsParamBean.setFirmwareVersion("");
        }
        if (!TextUtils.isEmpty(this.mobileType)) {
            faqsParamBean.setMobileType(this.mobileType);
        } else {
            faqsParamBean.setMobileType("");
        }
        Boolean bool = this.uploadLogSupport;
        if (bool != null) {
            faqsParamBean.setUploadLogSupport(bool);
        }
        if (!TextUtils.isEmpty(this.appLogFileName)) {
            faqsParamBean.setAppLogFileName(this.appLogFileName);
        }
        if (!TextUtils.isEmpty(this.dutLogFileName)) {
            faqsParamBean.setDutLogFileName(this.dutLogFileName);
        }
        if (!TextUtils.isEmpty(this.token)) {
            faqsParamBean.setToken(this.token);
        } else {
            faqsParamBean.setToken("");
        }
        if (!TextUtils.isEmpty(this.authorization)) {
            faqsParamBean.setAuthorization(this.authorization);
        } else {
            faqsParamBean.setAuthorization("");
        }
        if (!TextUtils.isEmpty(this.appType)) {
            faqsParamBean.setAppType(this.appType);
        } else {
            faqsParamBean.setAppType("");
        }
        if (!TextUtils.isEmpty(this.platform)) {
            faqsParamBean.setPlatform(this.platform);
        } else {
            faqsParamBean.setPlatform("");
        }
        if (!TextUtils.isEmpty(this.deviceId)) {
            faqsParamBean.setDeviceId(this.deviceId);
        } else {
            faqsParamBean.setDeviceId("");
        }
        Boolean bool2 = this.showISPContactInfo;
        if (bool2 != null) {
            faqsParamBean.setShowISPContactInfo(bool2);
        }
        ErrorInfoBean errorInfoBean = this.errorInfo;
        if (errorInfoBean != null) {
            faqsParamBean.setErrorInfo(errorInfoBean);
        }
        return b.a().z(faqsParamBean);
    }
}
