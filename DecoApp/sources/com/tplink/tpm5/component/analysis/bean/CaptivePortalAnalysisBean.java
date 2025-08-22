package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import rd.b;

public class CaptivePortalAnalysisBean {
    @SerializedName("authentication_type")
    private String authenticationType;
    private Boolean enable;
    @SerializedName("login_page_diy")
    private Boolean loginPageDiy;
    private Boolean logo;
    @SerializedName("picture_aspect_ratio")
    private String pictureAspectRatio;
    @SerializedName("redirect_enable")
    private Boolean redirectEnable;
    @SerializedName("term_of_use")
    private Boolean termOfUse;
    @SerializedName("time_limit")
    private Integer timeLimit;
    private Boolean title;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AuthenticationType {
        public static final String NONE = "none";
        public static final String PASSWORD = "password";
    }

    public CaptivePortalAnalysisBean() {
    }

    public CaptivePortalAnalysisBean(CaptivePortalBean captivePortalBean) {
        this.enable = captivePortalBean.getEnable();
        if (captivePortalBean.getAuthentication() != null) {
            String str = "none";
            this.authenticationType = !str.equals(captivePortalBean.getAuthentication().getEncryptionType()) ? AuthenticationType.PASSWORD : str;
        }
        this.timeLimit = captivePortalBean.getTimeLimit();
        if (captivePortalBean.getRedirectUrl() != null) {
            this.redirectEnable = captivePortalBean.getRedirectUrl().getEnable();
        }
        this.loginPageDiy = Boolean.valueOf(captivePortalBean.getLoginPage() != null);
        if (captivePortalBean.getLoginPage() != null) {
            if (captivePortalBean.getLoginPage().getLogo() != null) {
                this.logo = Boolean.TRUE;
            }
            if (captivePortalBean.getLoginPage().getTitle() != null) {
                this.title = Boolean.TRUE;
            }
            if (captivePortalBean.getLoginPage().getTerms() != null) {
                this.termOfUse = Boolean.TRUE;
            }
        }
    }

    public CaptivePortalAnalysisBean(String str) {
        this.pictureAspectRatio = str;
    }

    public String getAuthenticationType() {
        return this.authenticationType;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getLoginPageDiy() {
        return this.loginPageDiy;
    }

    public Boolean getLogo() {
        return this.logo;
    }

    public String getPictureAspectRatio() {
        return this.pictureAspectRatio;
    }

    public Boolean getRedirectEnable() {
        return this.redirectEnable;
    }

    public Boolean getTermOfUse() {
        return this.termOfUse;
    }

    public Integer getTimeLimit() {
        return this.timeLimit;
    }

    public Boolean getTitle() {
        return this.title;
    }

    public void setAuthenticationType(String str) {
        this.authenticationType = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setLoginPageDiy(Boolean bool) {
        this.loginPageDiy = bool;
    }

    public void setLogo(Boolean bool) {
        this.logo = bool;
    }

    public void setPictureAspectRatio(String str) {
        this.pictureAspectRatio = str;
    }

    public void setRedirectEnable(Boolean bool) {
        this.redirectEnable = bool;
    }

    public void setTermOfUse(Boolean bool) {
        this.termOfUse = bool;
    }

    public void setTimeLimit(Integer num) {
        this.timeLimit = num;
    }

    public void setTitle(Boolean bool) {
        this.title = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
