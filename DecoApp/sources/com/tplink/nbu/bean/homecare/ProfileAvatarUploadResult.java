package com.tplink.nbu.bean.homecare;

import java.util.List;

public class ProfileAvatarUploadResult {
    private AvatarUploadInfoBean customAvatarInfo;

    public static class AvatarHttpParamBean {
        private String key;
        private String value;

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public static class AvatarUploadHttpInfo {
        private String digestName;
        private String digestType;
        private String formDataFieldFileName;
        private List<AvatarHttpParamBean> formDataFields;
        private List<AvatarHttpParamBean> headers;
        private String method;
        private String uploadExpireAt;
        private String uploadType;
        private String url;

        public String getDigestName() {
            return this.digestName;
        }

        public String getDigestType() {
            return this.digestType;
        }

        public String getFormDataFieldFileName() {
            return this.formDataFieldFileName;
        }

        public List<AvatarHttpParamBean> getFormDataFields() {
            return this.formDataFields;
        }

        public List<AvatarHttpParamBean> getHeaders() {
            return this.headers;
        }

        public String getMethod() {
            return this.method;
        }

        public String getUploadExpireAt() {
            return this.uploadExpireAt;
        }

        public String getUploadType() {
            return this.uploadType;
        }

        public String getUrl() {
            return this.url;
        }

        public void setDigestName(String str) {
            this.digestName = str;
        }

        public void setDigestType(String str) {
            this.digestType = str;
        }

        public void setFormDataFieldFileName(String str) {
            this.formDataFieldFileName = str;
        }

        public void setFormDataFields(List<AvatarHttpParamBean> list) {
            this.formDataFields = list;
        }

        public void setHeaders(List<AvatarHttpParamBean> list) {
            this.headers = list;
        }

        public void setMethod(String str) {
            this.method = str;
        }

        public void setUploadExpireAt(String str) {
            this.uploadExpireAt = str;
        }

        public void setUploadType(String str) {
            this.uploadType = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public static class AvatarUploadInfoBean {
        private String expireAt;
        private String provider;
        private String uid;
        private AvatarUploadHttpInfo uploadInfo;

        public String getExpireAt() {
            return this.expireAt;
        }

        public String getProvider() {
            return this.provider;
        }

        public String getUid() {
            return this.uid;
        }

        public AvatarUploadHttpInfo getUploadInfo() {
            return this.uploadInfo;
        }

        public void setExpireAt(String str) {
            this.expireAt = str;
        }

        public void setProvider(String str) {
            this.provider = str;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public void setUploadInfo(AvatarUploadHttpInfo avatarUploadHttpInfo) {
            this.uploadInfo = avatarUploadHttpInfo;
        }
    }

    public AvatarUploadInfoBean getCustomAvatarInfo() {
        return this.customAvatarInfo;
    }

    public void setCustomAvatarInfo(AvatarUploadInfoBean avatarUploadInfoBean) {
        this.customAvatarInfo = avatarUploadInfoBean;
    }
}
