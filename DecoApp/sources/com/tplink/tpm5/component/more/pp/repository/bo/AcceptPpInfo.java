package com.tplink.tpm5.component.more.pp.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

public class AcceptPpInfo {
    @SerializedName("accepted_pp_list")
    private List<String> acceptedPpList;
    @SerializedName("has_accepted_pp_list")
    private List<String> hasAcceptedPpList;
    @SerializedName("reject_pp_list")
    private List<String> rejectPpList;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PrivacyPolicy {
        public static final String FING = "fing";
        public static final String FSECURE = "f_secure";
    }

    public AcceptPpInfo() {
    }

    public AcceptPpInfo(List<String> list) {
        this.acceptedPpList = list;
    }

    public AcceptPpInfo(boolean z10, String str) {
        if (z10) {
            this.acceptedPpList = Collections.singletonList(str);
        } else {
            this.rejectPpList = Collections.singletonList(str);
        }
    }

    public List<String> getAcceptedPpList() {
        return this.acceptedPpList;
    }

    public List<String> getHasAcceptedPpList() {
        return this.hasAcceptedPpList;
    }

    public List<String> getRejectPpList() {
        return this.rejectPpList;
    }

    public boolean isAcceptFingPp() {
        List<String> list = this.acceptedPpList;
        return list != null && list.contains(PrivacyPolicy.FING);
    }

    public boolean isAlreadyAcceptFingPp() {
        List<String> list = this.hasAcceptedPpList;
        return list != null && list.contains(PrivacyPolicy.FING);
    }

    public void setAcceptedPpList(List<String> list) {
        this.acceptedPpList = list;
    }

    public void setHasAcceptedPpList(List<String> list) {
        this.hasAcceptedPpList = list;
    }

    public void setRejectPpList(List<String> list) {
        this.rejectPpList = list;
    }
}
