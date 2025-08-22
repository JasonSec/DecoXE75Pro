package com.tplink.tpm5.component.quicksetup.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class DslIspProfileBean implements Parcelable {
    public static final Parcelable.Creator<DslIspProfileBean> CREATOR = new a();
    @SerializedName("aftr_name")
    private String aftrName;
    @SerializedName("atm_encap")
    private String atmEncap;
    @SerializedName("bind_to_internet")
    private Boolean bindToInternet;
    @SerializedName("dial_type")
    private String dialType;
    @SerializedName("ip_stack")
    private String ipStack;
    @SerializedName("v6_dial_type")
    private String ipv6DialType;
    @SerializedName("isp_name")
    private String ispName;
    @SerializedName("mer_enable")
    private Boolean merEnable;
    @SerializedName("xdsl_type")
    private String mode;
    @SerializedName("default_password")
    private String password;
    @SerializedName("password_editable")
    private Boolean passwordEditable;
    @SerializedName("username_postfix")
    private String postfix;
    @SerializedName("username_prefix")
    private String prefix;
    private Integer priority;
    private String type;
    @SerializedName("default_username")
    private String username;
    @SerializedName("username_append")
    private UsernameAppendBean usernameAppendBean;
    @SerializedName("username_editable")
    private Boolean usernameEditable;
    private Integer vci;
    @SerializedName("vlan_id")
    private Integer vlanId;
    private Integer vpi;
    private Integer vtag;

    public static class AccessNumberBean implements Serializable {
        private static final long serialVersionUID = -5817474515169187753L;
        @SerializedName("auto_fill_rule")
        private AutoFillRuleBean autoFillRule;
        private SizeBean sizes;
        private String value;

        public AutoFillRuleBean getAutoFillRule() {
            return this.autoFillRule;
        }

        public SizeBean getSizes() {
            return this.sizes;
        }

        public String getValue() {
            return this.value;
        }

        public void setAutoFillRule(AutoFillRuleBean autoFillRuleBean) {
            this.autoFillRule = autoFillRuleBean;
        }

        public void setSizes(SizeBean sizeBean) {
            this.sizes = sizeBean;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public static class AutoFillRuleBean implements Serializable {
        private static final long serialVersionUID = 3721617165901531330L;
        private Integer length;
        private String value;

        public Integer getLength() {
            return this.length;
        }

        public String getValue() {
            return this.value;
        }

        public void setLength(Integer num) {
            this.length = num;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public static class CoUserNumberBean implements Serializable {
        private static final long serialVersionUID = 1846796151517034080L;
        private SizeBean sizes;
        private String value;

        public SizeBean getSizes() {
            return this.sizes;
        }

        public String getValue() {
            return this.value;
        }

        public void setSizes(SizeBean sizeBean) {
            this.sizes = sizeBean;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    public static class ConnectionIdentifierBean implements Serializable {
        private static final long serialVersionUID = 211211240665980362L;
        private SizeBean sizes;
        private String value;

        public SizeBean getSizes() {
            return this.sizes;
        }

        public String getValue() {
            return this.value;
        }

        public void setSizes(SizeBean sizeBean) {
            this.sizes = sizeBean;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IPStack {
        public static final String DUAL = "dual";
        public static final String IPv4 = "v4";
        public static final String IPv6 = "v6";
    }

    public static class SizeBean implements Serializable {
        private static final long serialVersionUID = -8713855005780701206L;
        private Integer max;
        private Integer min;

        public Integer getMax() {
            return this.max;
        }

        public Integer getMin() {
            return this.min;
        }

        public void setMax(Integer num) {
            this.max = num;
        }

        public void setMin(Integer num) {
            this.min = num;
        }
    }

    public static class UsernameAppendBean implements Serializable {
        private static final long serialVersionUID = 6245982589961458824L;
        @SerializedName("access_number")
        private AccessNumberBean accessNumber;
        @SerializedName("co_user_number")
        private CoUserNumberBean coUserNumber;
        @SerializedName("connection_identifier")
        private ConnectionIdentifierBean connectionIdentifier;

        public AccessNumberBean getAccessNumber() {
            return this.accessNumber;
        }

        public CoUserNumberBean getCoUserNumber() {
            return this.coUserNumber;
        }

        public ConnectionIdentifierBean getConnectionIdentifier() {
            return this.connectionIdentifier;
        }

        public void setAccessNumber(AccessNumberBean accessNumberBean) {
            this.accessNumber = accessNumberBean;
        }

        public void setCoUserNumber(CoUserNumberBean coUserNumberBean) {
            this.coUserNumber = coUserNumberBean;
        }

        public void setConnectionIdentifier(ConnectionIdentifierBean connectionIdentifierBean) {
            this.connectionIdentifier = connectionIdentifierBean;
        }
    }

    class a implements Parcelable.Creator<DslIspProfileBean> {
        a() {
        }

        /* renamed from: a */
        public DslIspProfileBean createFromParcel(Parcel parcel) {
            return new DslIspProfileBean(parcel);
        }

        /* renamed from: b */
        public DslIspProfileBean[] newArray(int i10) {
            return new DslIspProfileBean[i10];
        }
    }

    public DslIspProfileBean() {
        this.type = "isp";
    }

    protected DslIspProfileBean(Parcel parcel) {
        Boolean valueOf;
        this.type = "isp";
        this.type = parcel.readString();
        this.ispName = parcel.readString();
        this.mode = parcel.readString();
        Class<Integer> cls = Integer.class;
        this.vpi = (Integer) parcel.readValue(cls.getClassLoader());
        this.vci = (Integer) parcel.readValue(cls.getClassLoader());
        this.vtag = (Integer) parcel.readValue(cls.getClassLoader());
        this.dialType = parcel.readString();
        this.ipv6DialType = parcel.readString();
        this.atmEncap = parcel.readString();
        this.username = parcel.readString();
        this.password = parcel.readString();
        this.vlanId = (Integer) parcel.readValue(cls.getClassLoader());
        this.ipStack = parcel.readString();
        this.aftrName = parcel.readString();
        this.postfix = parcel.readString();
        this.prefix = parcel.readString();
        this.priority = (Integer) parcel.readValue(cls.getClassLoader());
        this.usernameAppendBean = (UsernameAppendBean) parcel.readValue(UsernameAppendBean.class.getClassLoader());
        byte readByte = parcel.readByte();
        boolean z10 = false;
        if (readByte == 0) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(readByte == 1);
        }
        this.bindToInternet = valueOf;
        this.merEnable = Boolean.valueOf(parcel.readByte() != 0 ? true : z10);
    }

    public DslIspProfileBean(String str) {
        this.type = str;
    }

    public int describeContents() {
        return 0;
    }

    public String getAftrName() {
        return this.aftrName;
    }

    public String getAtmEncap() {
        return this.atmEncap;
    }

    public Boolean getBindToInternet() {
        return this.bindToInternet;
    }

    public String getDialType() {
        return this.dialType;
    }

    public String getIPv6DialType() {
        return this.ipv6DialType;
    }

    public String getIpStack() {
        return this.ipStack;
    }

    public String getIspName() {
        return this.ispName;
    }

    public Boolean getMerEnable() {
        return this.merEnable;
    }

    public String getMode() {
        return this.mode;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPostfix() {
        return this.postfix;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public String getType() {
        return this.type;
    }

    public String getUsername() {
        return this.username;
    }

    public UsernameAppendBean getUsernameAppendBean() {
        return this.usernameAppendBean;
    }

    public Integer getVci() {
        return this.vci;
    }

    public Integer getVlanId() {
        return this.vlanId;
    }

    public Integer getVpi() {
        return this.vpi;
    }

    public Integer getVtag() {
        return this.vtag;
    }

    public boolean isAutoAccountProfile() {
        return !TextUtils.isEmpty(this.username) && !TextUtils.isEmpty(this.password);
    }

    public boolean isMerEnable() {
        Boolean bool = this.merEnable;
        return bool != null && bool.booleanValue();
    }

    public boolean isPasswordEditable() {
        return Boolean.TRUE.equals(this.passwordEditable);
    }

    public boolean isTelecomIspProfile() {
        return "Telekom".equals(this.ispName);
    }

    public boolean isUsernameEditable() {
        return Boolean.TRUE.equals(this.usernameEditable);
    }

    public void setAftrName(String str) {
        this.aftrName = str;
    }

    public void setAtmEncap(String str) {
        this.atmEncap = str;
    }

    public void setBindToInternet(Boolean bool) {
        this.bindToInternet = bool;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setIPv6DialType(String str) {
        this.ipv6DialType = str;
    }

    public void setIpStack(String str) {
        this.ipStack = str;
    }

    public void setIspName(String str) {
        this.ispName = str;
    }

    public void setMerEnable(Boolean bool) {
        this.merEnable = bool;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPasswordEditable(Boolean bool) {
        this.passwordEditable = bool;
    }

    public void setPostfix(String str) {
        this.postfix = str;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setUsernameAppendBean(UsernameAppendBean usernameAppendBean2) {
        this.usernameAppendBean = usernameAppendBean2;
    }

    public void setUsernameEditable(Boolean bool) {
        this.usernameEditable = bool;
    }

    public void setVci(Integer num) {
        this.vci = num;
    }

    public void setVlanId(Integer num) {
        this.vlanId = num;
    }

    public void setVpi(Integer num) {
        this.vpi = num;
    }

    public void setVtag(Integer num) {
        this.vtag = num;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.type);
        parcel.writeString(this.ispName);
        parcel.writeString(this.mode);
        parcel.writeValue(this.vpi);
        parcel.writeValue(this.vci);
        parcel.writeValue(this.vtag);
        parcel.writeString(this.dialType);
        parcel.writeString(this.ipv6DialType);
        parcel.writeString(this.atmEncap);
        parcel.writeString(this.username);
        parcel.writeString(this.password);
        parcel.writeValue(this.vlanId);
        parcel.writeString(this.ipStack);
        parcel.writeString(this.aftrName);
        parcel.writeString(this.postfix);
        parcel.writeString(this.prefix);
        parcel.writeValue(this.priority);
        parcel.writeSerializable(this.usernameAppendBean);
        Boolean bool = this.bindToInternet;
        byte b10 = 1;
        parcel.writeByte(bool == null ? 0 : bool.booleanValue() ? (byte) 1 : 2);
        Boolean bool2 = this.merEnable;
        if (bool2 == null || !bool2.booleanValue()) {
            b10 = 0;
        }
        parcel.writeByte(b10);
    }
}
