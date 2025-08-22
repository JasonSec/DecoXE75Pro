package com.tplink.tpm5.component.more.wireless.repository.bo;

import androidx.annotation.Nullable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

public class CaptivePortalBean implements Serializable {
    private AuthenticationBean authentication;
    private Boolean enable;
    @SerializedName("login_page")
    private LoginPageBean loginPage;
    @SerializedName("redirect_url")
    private RedirectUrlBean redirectUrl;
    @SerializedName("time_limit")
    private Integer timeLimit;

    public static class AuthenticationBean implements Serializable {
        @SerializedName("encryption_type")
        private String encryptionType;
        @JsonAdapter(Base64TypeAdapter.class)
        private String password;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            AuthenticationBean authenticationBean = (AuthenticationBean) obj;
            if (!Objects.equals(this.encryptionType, authenticationBean.encryptionType)) {
                return false;
            }
            return Objects.equals(this.password, authenticationBean.password);
        }

        public String getEncryptionType() {
            return this.encryptionType;
        }

        public String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.encryptionType, this.password});
        }

        public void setEncryptionType(String str) {
            this.encryptionType = str;
        }

        public void setPassword(String str) {
            this.password = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AuthenticationEncryptionType {
        public static final String NONE = "none";
        public static final String NORMAL = "normal";
    }

    public static class BackgroundBean implements Serializable {
        @SerializedName("bg_color")
        private String bgColor;
        /* access modifiers changed from: private */
        @SerializedName("custom_image")
        public CustomImageBean customImage;
        @SerializedName("is_support_image")
        private Boolean isSupportImage;
        private String type;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            BackgroundBean backgroundBean = (BackgroundBean) obj;
            if (!Objects.equals(this.isSupportImage, backgroundBean.isSupportImage) || !Objects.equals(this.type, backgroundBean.type) || !Objects.equals(this.bgColor, backgroundBean.bgColor)) {
                return false;
            }
            CustomImageBean customImageBean = this.customImage;
            CustomImageBean customImageBean2 = backgroundBean.customImage;
            return customImageBean != null ? customImageBean.equals(customImageBean2) : customImageBean2 == null;
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public CustomImageBean getCustomImage() {
            return this.customImage;
        }

        public Boolean getSupportImage() {
            return this.isSupportImage;
        }

        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.isSupportImage, this.type, this.bgColor, this.customImage});
        }

        public boolean isSupportImage() {
            return Boolean.TRUE.equals(this.isSupportImage);
        }

        public void setBgColor(String str) {
            this.bgColor = str;
        }

        public void setCustomImage(CustomImageBean customImageBean) {
            this.customImage = customImageBean;
        }

        public void setSupportImage(Boolean bool) {
            this.isSupportImage = bool;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface BackgroundType {
        public static final String COLOR = "color";
        public static final String IMAGE = "image";
    }

    public static class ButtonBean implements Serializable {
        @SerializedName("bg_color")
        private String bgColor;
        private String text;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            ButtonBean buttonBean = (ButtonBean) obj;
            if (!Objects.equals(this.bgColor, buttonBean.bgColor)) {
                return false;
            }
            return Objects.equals(this.text, buttonBean.text);
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getText() {
            return this.text;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.bgColor, this.text});
        }

        public void setBgColor(String str) {
            this.bgColor = str;
        }

        public void setText(String str) {
            this.text = str;
        }
    }

    public static class CustomImageBean implements Serializable {
        private String image;
        @SerializedName("image_md5")
        private String imageMd5;
        @SerializedName("image_url")
        private String imageUrl;
        private String port;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            CustomImageBean customImageBean = (CustomImageBean) obj;
            if (Objects.equals(this.image, customImageBean.image) && Objects.equals(this.imageMd5, customImageBean.imageMd5) && Objects.equals(this.imageUrl, customImageBean.imageUrl)) {
                return Objects.equals(this.port, customImageBean.port);
            }
            return false;
        }

        public String getImage() {
            return this.image;
        }

        public String getImageMd5() {
            return this.imageMd5;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getPort() {
            return this.port;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.image, this.imageMd5, this.imageUrl, this.port});
        }

        public void setImage(String str) {
            this.image = str;
        }

        public void setImageMd5(String str) {
            this.imageMd5 = str;
        }

        public void setImageUrl(String str) {
            this.imageUrl = str;
        }

        public void setPort(String str) {
            this.port = str;
        }
    }

    public static class LoginPageBean implements Serializable {
        private BackgroundBean background;
        private ButtonBean button;
        private LogoBean logo;
        private TermsBean terms;
        private TitleBean title;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            LoginPageBean loginPageBean = (LoginPageBean) obj;
            LogoBean logoBean = this.logo;
            boolean equals = logoBean != null ? logoBean.equals(loginPageBean.logo) : loginPageBean.logo == null;
            TitleBean titleBean = this.title;
            boolean equals2 = titleBean != null ? titleBean.equals(loginPageBean.title) : loginPageBean.title == null;
            ButtonBean buttonBean = this.button;
            boolean equals3 = buttonBean != null ? buttonBean.equals(loginPageBean.button) : loginPageBean.button == null;
            TermsBean termsBean = this.terms;
            boolean equals4 = termsBean != null ? termsBean.equals(loginPageBean.terms) : loginPageBean.terms == null;
            BackgroundBean backgroundBean = this.background;
            BackgroundBean backgroundBean2 = loginPageBean.background;
            return equals && equals2 && equals3 && equals4 && (backgroundBean != null ? backgroundBean.equals(backgroundBean2) : backgroundBean2 == null);
        }

        public BackgroundBean getBackground() {
            return this.background;
        }

        public CustomImageBean getBackgroundCustomImage() {
            BackgroundBean backgroundBean = this.background;
            if (backgroundBean != null) {
                return backgroundBean.customImage;
            }
            return null;
        }

        public ButtonBean getButton() {
            return this.button;
        }

        public LogoBean getLogo() {
            return this.logo;
        }

        public CustomImageBean getLogoCustomImage() {
            LogoBean logoBean = this.logo;
            if (logoBean != null) {
                return logoBean.customImage;
            }
            return null;
        }

        public TermsBean getTerms() {
            return this.terms;
        }

        public TitleBean getTitle() {
            return this.title;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.logo, this.title, this.button, this.terms, this.background});
        }

        public boolean isBackgroundImageSupport() {
            BackgroundBean backgroundBean = this.background;
            return backgroundBean != null && Boolean.TRUE.equals(backgroundBean.getSupportImage());
        }

        public boolean isLogoSupport() {
            LogoBean logoBean = this.logo;
            return logoBean != null && Boolean.TRUE.equals(logoBean.getSupported());
        }

        public boolean isTermsEnable() {
            TermsBean termsBean = this.terms;
            return termsBean != null && Boolean.TRUE.equals(termsBean.getEnable());
        }

        public void setBackground(BackgroundBean backgroundBean) {
            this.background = backgroundBean;
        }

        public void setButton(ButtonBean buttonBean) {
            this.button = buttonBean;
        }

        public void setLogo(LogoBean logoBean) {
            this.logo = logoBean;
        }

        public void setTerms(TermsBean termsBean) {
            this.terms = termsBean;
        }

        public void setTitle(TitleBean titleBean) {
            this.title = titleBean;
        }
    }

    public static class LogoBean implements Serializable {
        /* access modifiers changed from: private */
        @SerializedName("custom_image")
        public CustomImageBean customImage;
        @SerializedName("is_supported")
        private Boolean isSupported;
        private String type;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            LogoBean logoBean = (LogoBean) obj;
            if (!Objects.equals(this.isSupported, logoBean.isSupported) || !Objects.equals(this.type, logoBean.type)) {
                return false;
            }
            CustomImageBean customImageBean = this.customImage;
            CustomImageBean customImageBean2 = logoBean.customImage;
            return customImageBean != null ? customImageBean.equals(customImageBean2) : customImageBean2 == null;
        }

        public CustomImageBean getCustomImage() {
            return this.customImage;
        }

        public Boolean getSupported() {
            return this.isSupported;
        }

        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.isSupported, this.type, this.customImage});
        }

        public boolean isSupported() {
            return Boolean.TRUE.equals(this.isSupported);
        }

        public void setCustomImage(CustomImageBean customImageBean) {
            this.customImage = customImageBean;
        }

        public void setSupported(Boolean bool) {
            this.isSupported = bool;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LogoType {
        public static final String CUSTOM = "custom";
        public static final String DEFAULT = "default";
    }

    public static class RedirectUrlBean implements Serializable {
        private Boolean enable;
        private String url;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            RedirectUrlBean redirectUrlBean = (RedirectUrlBean) obj;
            if (!Objects.equals(this.enable, redirectUrlBean.enable)) {
                return false;
            }
            return Objects.equals(this.url, redirectUrlBean.url);
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.enable, this.url});
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public static class TermsBean implements Serializable {
        private Boolean enable;
        @SerializedName("pop_contents")
        private String popContents;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            TermsBean termsBean = (TermsBean) obj;
            if (!Objects.equals(this.enable, termsBean.enable)) {
                return false;
            }
            return Objects.equals(this.popContents, termsBean.popContents);
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public String getPopContents() {
            return this.popContents;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.enable, this.popContents});
        }

        public boolean isEnable() {
            return Boolean.TRUE.equals(this.enable);
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }

        public void setPopContents(String str) {
            this.popContents = str;
        }
    }

    public static class TitleBean implements Serializable {
        private String color;
        private String text;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            TitleBean titleBean = (TitleBean) obj;
            if (!Objects.equals(this.text, titleBean.text)) {
                return false;
            }
            return Objects.equals(this.color, titleBean.color);
        }

        public String getColor() {
            return this.color;
        }

        public String getText() {
            return this.text;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.text, this.color});
        }

        public void setColor(String str) {
            this.color = str;
        }

        public void setText(String str) {
            this.text = str;
        }
    }

    public AuthenticationBean getAuthentication() {
        return this.authentication;
    }

    public CustomImageBean getBackgroundCustomImage() {
        LoginPageBean loginPageBean = this.loginPage;
        if (loginPageBean == null || loginPageBean.getBackground() == null) {
            return null;
        }
        return this.loginPage.getBackground().getCustomImage();
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public LoginPageBean getLoginPage() {
        return this.loginPage;
    }

    public CustomImageBean getLogoCustomImage() {
        LoginPageBean loginPageBean = this.loginPage;
        if (loginPageBean == null || loginPageBean.getLogo() == null) {
            return null;
        }
        return this.loginPage.getLogo().getCustomImage();
    }

    public RedirectUrlBean getRedirectUrl() {
        return this.redirectUrl;
    }

    public Integer getTimeLimit() {
        return this.timeLimit;
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public boolean isLoginPageBackgroundImageSupport() {
        LoginPageBean loginPageBean = this.loginPage;
        return (loginPageBean == null || loginPageBean.getBackground() == null || !Boolean.TRUE.equals(this.loginPage.getBackground().getSupportImage())) ? false : true;
    }

    public boolean isLoginPageLogoSupport() {
        LoginPageBean loginPageBean = this.loginPage;
        return (loginPageBean == null || loginPageBean.getLogo() == null || !Boolean.TRUE.equals(this.loginPage.getLogo().getSupported())) ? false : true;
    }

    public boolean isLoginPageTermsEnable() {
        LoginPageBean loginPageBean = this.loginPage;
        return (loginPageBean == null || loginPageBean.getTerms() == null || !Boolean.TRUE.equals(this.loginPage.getTerms().getEnable())) ? false : true;
    }

    public boolean isRedirectUrlEnable() {
        RedirectUrlBean redirectUrlBean = this.redirectUrl;
        return redirectUrlBean != null && Boolean.TRUE.equals(redirectUrlBean.getEnable());
    }

    public void setAuthentication(AuthenticationBean authenticationBean) {
        this.authentication = authenticationBean;
    }

    public void setBackgroundCustomImage(CustomImageBean customImageBean) {
        LoginPageBean loginPageBean = this.loginPage;
        if (loginPageBean != null && loginPageBean.getBackground() != null) {
            this.loginPage.getBackground().setCustomImage(customImageBean);
        }
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setLoginPage(LoginPageBean loginPageBean) {
        this.loginPage = loginPageBean;
    }

    public void setLogoCustomImage(CustomImageBean customImageBean) {
        LoginPageBean loginPageBean = this.loginPage;
        if (loginPageBean != null && loginPageBean.getLogo() != null) {
            this.loginPage.getLogo().setCustomImage(customImageBean);
        }
    }

    public void setRedirectUrl(RedirectUrlBean redirectUrlBean) {
        this.redirectUrl = redirectUrlBean;
    }

    public void setTimeLimit(Integer num) {
        this.timeLimit = num;
    }
}
