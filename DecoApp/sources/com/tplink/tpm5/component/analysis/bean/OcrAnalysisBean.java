package com.tplink.tpm5.component.analysis.bean;

import android.os.Build;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.gson.annotations.SerializedName;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import xd.b;

public class OcrAnalysisBean {
    public static final String BARCODE = "barcode";
    public static final String MANUALLY = "manually";
    public static final String QRCODE = "qr_code";
    @SerializedName("flow_type")
    private String flowType;
    @SerializedName("mobile_os_version")
    private String mobileOsVersion;
    @SerializedName("mobile_type")
    private String mobileType;
    @SerializedName("model_type")
    private String modelType;
    @SerializedName("model_type_scanned")
    private String modelTypeScanned;
    @SerializedName("model_type_selected")
    private String modelTypeSelected;
    @SerializedName("scan_content")
    private String scanContent;
    @SerializedName("scan_time")
    private String scanTime;
    @SerializedName("scan_type")
    private String scanType;
    @SerializedName("stay_time")
    private String stayTime;
    @SerializedName("user_id")
    private String userIdMd5;

    public OcrAnalysisBean() {
    }

    public OcrAnalysisBean(String str) {
        this.modelTypeSelected = str;
    }

    private static String generateMobileOsVersion() {
        return (AppPlatform.ANDROID + Build.VERSION.RELEASE).toLowerCase();
    }

    private static String generateMobileType() {
        String str;
        String str2;
        String str3 = Build.BRAND;
        if (str3 == null || (str = Build.MODEL) == null || (str2 = Build.DEVICE) == null) {
            return "";
        }
        return str3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str + "(" + str2 + ")";
    }

    public static OcrAnalysisBean getMobileInfo() {
        OcrAnalysisBean ocrAnalysisBean = new OcrAnalysisBean();
        ocrAnalysisBean.setMobileType(generateMobileType());
        ocrAnalysisBean.setMobileOsVersion(generateMobileOsVersion());
        return ocrAnalysisBean;
    }

    public static OcrAnalysisBean getMobileInfo(String str) {
        OcrAnalysisBean ocrAnalysisBean = new OcrAnalysisBean(str);
        ocrAnalysisBean.setMobileType(generateMobileType());
        ocrAnalysisBean.setMobileOsVersion(generateMobileOsVersion());
        return ocrAnalysisBean;
    }

    public static OcrAnalysisBean getNotFoundInfo(String str, String str2) {
        OcrAnalysisBean mobileInfo = getMobileInfo(str);
        mobileInfo.setUserIdMd5(str2);
        mobileInfo.setFlowType(MANUALLY);
        return mobileInfo;
    }

    public static OcrAnalysisBean getNotFoundInfo(String str, String str2, String str3) {
        OcrAnalysisBean ocrAnalysisBean = new OcrAnalysisBean();
        ocrAnalysisBean.setModelTypeScanned(str);
        ocrAnalysisBean.setMobileType(generateMobileType());
        ocrAnalysisBean.setMobileOsVersion(generateMobileOsVersion());
        ocrAnalysisBean.setUserIdMd5(str2);
        ocrAnalysisBean.setFlowType(str3);
        return ocrAnalysisBean;
    }

    public static OcrAnalysisBean getScanFailInfo(String str, OcrAnalyzeResult ocrAnalyzeResult) {
        OcrAnalysisBean mobileInfo = getMobileInfo(str);
        mobileInfo.setScanType((b.i(ocrAnalyzeResult.getQrText()) || ocrAnalyzeResult.isQrCodeResultValid()) ? "barcode" : QRCODE);
        if (ocrAnalyzeResult.isOnboardingDeviceModelValid()) {
            mobileInfo.setModelTypeScanned(ocrAnalyzeResult.getDeviceModelAbbr());
        } else {
            mobileInfo.setScanContent(mobileInfo.getScanType().equals(QRCODE) ? ocrAnalyzeResult.getQrText() : ocrAnalyzeResult.getDeviceModelAbbr());
        }
        return mobileInfo;
    }

    public static OcrAnalysisBean getScanSuccessInfo(String str, OcrAnalyzeResult ocrAnalyzeResult, String str2, String str3) {
        OcrAnalysisBean mobileInfo = getMobileInfo(str);
        mobileInfo.setModelTypeScanned(ocrAnalyzeResult.getDeviceModelAbbr());
        mobileInfo.setScanType((b.i(ocrAnalyzeResult.getQrText()) || !ocrAnalyzeResult.isQrCodeResultValid()) ? "barcode" : QRCODE);
        mobileInfo.setScanTime(str2);
        mobileInfo.setStayTime(str3);
        return mobileInfo;
    }

    public static OcrAnalysisBean getScanSuccessInfo(boolean z10, String str, OcrAnalyzeResult ocrAnalyzeResult) {
        OcrAnalysisBean mobileInfo = getMobileInfo();
        if (z10) {
            mobileInfo.setModelType(str);
        } else {
            mobileInfo.setModelTypeSelected(str);
            mobileInfo.setModelTypeScanned(ocrAnalyzeResult.getDeviceModelAbbr());
        }
        mobileInfo.setScanType((b.i(ocrAnalyzeResult.getQrText()) || !ocrAnalyzeResult.isQrCodeResultValid()) ? "barcode" : QRCODE);
        return mobileInfo;
    }

    public String getFlowType() {
        return this.flowType;
    }

    public String getMobileOsVersion() {
        return this.mobileOsVersion;
    }

    public String getMobileType() {
        return this.mobileType;
    }

    public String getModelType() {
        return this.modelType;
    }

    public String getModelTypeScanned() {
        return this.modelTypeScanned;
    }

    public String getModelTypeSelected() {
        return this.modelTypeSelected;
    }

    public String getScanContent() {
        return this.scanContent;
    }

    public String getScanTime() {
        return this.scanTime;
    }

    public String getScanType() {
        return this.scanType;
    }

    public String getStayTime() {
        return this.stayTime;
    }

    public String getUserIdMd5() {
        return this.userIdMd5;
    }

    public void setFlowType(String str) {
        this.flowType = str;
    }

    public void setMobileOsVersion(String str) {
        this.mobileOsVersion = str;
    }

    public void setMobileType(String str) {
        this.mobileType = str;
    }

    public void setModelType(String str) {
        this.modelType = str;
    }

    public void setModelTypeScanned(String str) {
        this.modelTypeScanned = str;
    }

    public void setModelTypeSelected(String str) {
        this.modelTypeSelected = str;
    }

    public void setScanContent(String str) {
        this.scanContent = str;
    }

    public void setScanTime(String str) {
        this.scanTime = str;
    }

    public void setScanType(String str) {
        this.scanType = str;
    }

    public void setStayTime(String str) {
        this.stayTime = str;
    }

    public void setUserIdMd5(String str) {
        this.userIdMd5 = str;
    }

    public String toString() {
        return rd.b.a().z(this);
    }
}
