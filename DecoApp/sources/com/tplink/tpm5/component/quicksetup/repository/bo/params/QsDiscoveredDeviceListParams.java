package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class QsDiscoveredDeviceListParams {
    @SerializedName("tss_mac_list")
    private List<String> tssMacList;
    private String type = DiscoverType.TSS;

    @Retention(RetentionPolicy.SOURCE)
    private @interface DiscoverType {
        public static final String MANUAL = "manual";
        public static final String TSS = "tss";
    }

    public QsDiscoveredDeviceListParams(List<String> list) {
        this.tssMacList = list;
    }

    public List<String> getTssMacList() {
        return this.tssMacList;
    }

    public String getType() {
        return this.type;
    }

    public void setTssMacList(List<String> list) {
        this.tssMacList = list;
    }

    public void setType(String str) {
        this.type = str;
    }
}
