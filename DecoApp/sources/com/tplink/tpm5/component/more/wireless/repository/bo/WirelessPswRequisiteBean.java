package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class WirelessPswRequisiteBean implements Serializable {
    @SerializedName("max_digits")
    private int maxDigits;
    @SerializedName("min_digits")
    private int minDigits;
    @SerializedName("min_optional_options")
    private int minOption;
    @SerializedName("optional_charset")
    private List<String> optionalCharSet;
    @SerializedName("required_charset")
    private List<String> requiredCharSet;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PswCharSetType {
        public static final String LOWERCASE = "lowercase";
        public static final String NUMBER = "number";
        public static final String SYMBOL = "symbol";
        public static final String UPPERCASE = "uppercase";
    }

    public int getMaxDigits() {
        return this.maxDigits;
    }

    public int getMinDigits() {
        return this.minDigits;
    }

    public int getMinOption() {
        return this.minOption;
    }

    public List<String> getOptionalCharSet() {
        return this.optionalCharSet;
    }

    public List<String> getRequireCharSet() {
        return this.requiredCharSet;
    }

    public void setMaxDigits(int i10) {
        this.maxDigits = i10;
    }

    public void setMinDigits(int i10) {
        this.minDigits = i10;
    }

    public void setMinOption(int i10) {
        this.minOption = i10;
    }

    public void setOptionalCharSet(List<String> list) {
        this.optionalCharSet = list;
    }

    public void setRequireCharSet(List<String> list) {
        this.requiredCharSet = list;
    }
}
