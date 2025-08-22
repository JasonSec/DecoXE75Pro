package com.tplink.tpm5.component.more.wireless.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CaptivePortalParams implements Serializable {
    @SerializedName("background_image_md5")
    private String backgroundImageMd5;
    @SerializedName("image_download_method")
    private String imageDownloadMethod;
    @SerializedName("logo_image_md5")
    private String logoImageMd5;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownloadMethod {
        public static final String HTTPS = "https";
        public static final String TMP = "tmp";
    }

    public CaptivePortalParams() {
    }

    public CaptivePortalParams(String str, String str2) {
        this.logoImageMd5 = str;
        this.backgroundImageMd5 = str2;
    }

    public String getBackgroundImageMd5() {
        return this.backgroundImageMd5;
    }

    public String getImageDownloadMethod() {
        return this.imageDownloadMethod;
    }

    public String getLogoImageMd5() {
        return this.logoImageMd5;
    }

    public void setBackgroundImageMd5(String str) {
        this.backgroundImageMd5 = str;
    }

    public void setImageDownloadMethod(String str) {
        this.imageDownloadMethod = str;
    }

    public void setLogoImageMd5(String str) {
        this.logoImageMd5 = str;
    }
}
