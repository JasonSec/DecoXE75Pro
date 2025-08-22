package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import androidx.annotation.Nullable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

public class PhoneNumberBean implements Serializable {
    private String address;
    @SerializedName("area_code")
    private String areaCode;
    @SerializedName("auth_id")
    private String authId;
    private CodecBean codec;
    private String extension;
    @SerializedName("number_id")

    /* renamed from: id  reason: collision with root package name */
    private String f68779id;
    @SerializedName("isp_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private String number;
    @SerializedName("outproxy")
    private String outProxy;
    @SerializedName("outproxy_port")
    private String outProxyPort;
    private String password;
    @SerializedName("proxy")
    private String proxy;
    @SerializedName("proxy_port")
    private String proxyPort;
    @SerializedName("reg_port")
    private String regPort;
    @SerializedName("register_via_outbound_proxy")
    private boolean regViaOutProxy;
    @SerializedName("sec_address")
    private String secAddress;
    private String status;
    private String type;

    public static class CodecBean implements Serializable {
        @SerializedName("G.726_32")
        private Integer g726Dot32;
        @SerializedName("G.729a/b")
        private Integer g729ADotB;
        @SerializedName("G.711ALaw")
        private Integer gDot711ALaw;
        @SerializedName("G.711MuLaw")
        private Integer gDot711MuLaw;
        @SerializedName("G.722")
        private Integer gDot722;
        @SerializedName("X_TP_T38")
        private Integer xDotTPDotT38;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CodecBean codecBean = (CodecBean) obj;
            return Objects.equals(this.gDot711MuLaw, codecBean.gDot711MuLaw) && Objects.equals(this.gDot711ALaw, codecBean.gDot711ALaw) && Objects.equals(this.g726Dot32, codecBean.g726Dot32) && Objects.equals(this.g729ADotB, codecBean.g729ADotB) && Objects.equals(this.gDot722, codecBean.gDot722) && Objects.equals(this.xDotTPDotT38, codecBean.xDotTPDotT38);
        }

        public Integer getG726Dot32() {
            return this.g726Dot32;
        }

        public Integer getG729ADotB() {
            return this.g729ADotB;
        }

        public Integer getgDot711ALaw() {
            return this.gDot711ALaw;
        }

        public Integer getgDot711MuLaw() {
            return this.gDot711MuLaw;
        }

        public Integer getgDot722() {
            return this.gDot722;
        }

        public Integer getxDotTPDotT38() {
            return this.xDotTPDotT38;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.gDot711MuLaw, this.gDot711ALaw, this.g726Dot32, this.g729ADotB, this.gDot722, this.xDotTPDotT38});
        }

        public void merge(CodecBean codecBean) {
            if (codecBean != null) {
                this.gDot711MuLaw = codecBean.gDot711MuLaw;
                this.gDot711ALaw = codecBean.gDot711ALaw;
                this.g726Dot32 = codecBean.g726Dot32;
                this.g729ADotB = codecBean.g729ADotB;
                this.gDot722 = codecBean.gDot722;
                this.xDotTPDotT38 = codecBean.xDotTPDotT38;
            }
        }

        public void setG726Dot32(Integer num) {
            this.g726Dot32 = num;
        }

        public void setG729ADotB(Integer num) {
            this.g729ADotB = num;
        }

        public void setgDot711ALaw(Integer num) {
            this.gDot711ALaw = num;
        }

        public void setgDot711MuLaw(Integer num) {
            this.gDot711MuLaw = num;
        }

        public void setgDot722(Integer num) {
            this.gDot722 = num;
        }

        public void setxDotTPDotT38(Integer num) {
            this.xDotTPDotT38 = num;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PhoneStatus {
        public static final String OFFLINE = "offline";
        public static final String ONLINE = "online";
        public static final String REGISTERING = "registering";
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberBean)) {
            return false;
        }
        PhoneNumberBean phoneNumberBean = (PhoneNumberBean) obj;
        return this.name == null ? Objects.equals(this.type, phoneNumberBean.type) && Objects.equals(this.number, phoneNumberBean.number) && Objects.equals(this.areaCode, phoneNumberBean.areaCode) && Objects.equals(this.address, phoneNumberBean.address) && Objects.equals(this.secAddress, phoneNumberBean.secAddress) && Objects.equals(this.authId, phoneNumberBean.authId) && Objects.equals(this.password, phoneNumberBean.password) && Objects.equals(this.regPort, phoneNumberBean.regPort) && Objects.equals(this.proxy, phoneNumberBean.proxy) && Objects.equals(this.proxyPort, phoneNumberBean.proxyPort) && Objects.equals(this.outProxy, phoneNumberBean.outProxy) && Objects.equals(this.outProxyPort, phoneNumberBean.outProxyPort) && this.regViaOutProxy == phoneNumberBean.regViaOutProxy && Objects.equals(this.extension, phoneNumberBean.extension) && Objects.equals(this.codec, phoneNumberBean.codec) : Objects.equals(this.type, phoneNumberBean.type) && Objects.equals(this.name, phoneNumberBean.name) && Objects.equals(this.number, phoneNumberBean.number) && Objects.equals(this.areaCode, phoneNumberBean.areaCode) && Objects.equals(this.address, phoneNumberBean.address) && Objects.equals(this.secAddress, phoneNumberBean.secAddress) && Objects.equals(this.authId, phoneNumberBean.authId) && Objects.equals(this.password, phoneNumberBean.password) && Objects.equals(this.regPort, phoneNumberBean.regPort) && Objects.equals(this.proxy, phoneNumberBean.proxy) && Objects.equals(this.proxyPort, phoneNumberBean.proxyPort) && Objects.equals(this.outProxy, phoneNumberBean.outProxy) && Objects.equals(this.outProxyPort, phoneNumberBean.outProxyPort) && this.regViaOutProxy == phoneNumberBean.regViaOutProxy && Objects.equals(this.extension, phoneNumberBean.extension) && Objects.equals(this.codec, phoneNumberBean.codec);
    }

    public String getAddress() {
        return this.address;
    }

    public String getAreaCode() {
        return this.areaCode;
    }

    public String getAuthId() {
        return this.authId;
    }

    public CodecBean getCodec() {
        return this.codec;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getId() {
        return this.f68779id;
    }

    public String getName() {
        return this.name;
    }

    public String getNumber() {
        return this.number;
    }

    public String getOutProxy() {
        return this.outProxy;
    }

    public String getOutProxyPort() {
        return this.outProxyPort;
    }

    public String getPassword() {
        return this.password;
    }

    public String getProxy() {
        return this.proxy;
    }

    public String getProxyPort() {
        return this.proxyPort;
    }

    public String getRegPort() {
        return this.regPort;
    }

    public String getSecAddress() {
        return this.secAddress;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.name, this.number, this.areaCode, this.address, this.secAddress, this.authId, this.password, this.regPort, this.proxy, this.proxyPort, this.outProxy, this.outProxyPort, Boolean.valueOf(this.regViaOutProxy), this.extension, this.codec});
    }

    public boolean isRegViaOutProxy() {
        return this.regViaOutProxy;
    }

    public void merge(PhoneNumberBean phoneNumberBean) {
        if (phoneNumberBean != null) {
            this.status = phoneNumberBean.status;
            this.type = phoneNumberBean.type;
            this.name = phoneNumberBean.name;
            this.areaCode = phoneNumberBean.areaCode;
            this.number = phoneNumberBean.number;
            this.address = phoneNumberBean.address;
            this.secAddress = phoneNumberBean.secAddress;
            this.authId = phoneNumberBean.authId;
            this.password = phoneNumberBean.password;
            this.regPort = phoneNumberBean.regPort;
            this.proxy = phoneNumberBean.proxy;
            this.proxyPort = phoneNumberBean.proxyPort;
            this.outProxy = phoneNumberBean.outProxy;
            this.outProxyPort = phoneNumberBean.outProxyPort;
            this.regViaOutProxy = phoneNumberBean.regViaOutProxy;
            this.extension = phoneNumberBean.extension;
            this.codec = phoneNumberBean.codec;
        }
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setAreaCode(String str) {
        this.areaCode = str;
    }

    public void setAuthId(String str) {
        this.authId = str;
    }

    public void setCodec(CodecBean codecBean) {
        this.codec = codecBean;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setId(String str) {
        this.f68779id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setOutProxy(String str) {
        this.outProxy = str;
    }

    public void setOutProxyPort(String str) {
        this.outProxyPort = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setProxy(String str) {
        this.proxy = str;
    }

    public void setProxyPort(String str) {
        this.proxyPort = str;
    }

    public void setRegPort(String str) {
        this.regPort = str;
    }

    public void setRegViaOutProxy(boolean z10) {
        this.regViaOutProxy = z10;
    }

    public void setSecAddress(String str) {
        this.secAddress = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
